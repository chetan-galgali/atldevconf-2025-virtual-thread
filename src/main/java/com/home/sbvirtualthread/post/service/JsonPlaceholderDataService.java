package com.home.sbvirtualthread.post.service;

import com.home.sbvirtualthread.comment.dto.CommentDto;
import com.home.sbvirtualthread.comment.entity.Comment;
import com.home.sbvirtualthread.comment.mapper.CommentMapper;
import com.home.sbvirtualthread.comment.service.CommentService;
import com.home.sbvirtualthread.post.dto.PostDto;
import com.home.sbvirtualthread.post.dto.PostWCommentsDto;
import com.home.sbvirtualthread.post.entity.Post;
import com.home.sbvirtualthread.post.entity.PostWComments;
import com.home.sbvirtualthread.post.mapper.PostMapper;
import lombok.extern.slf4j.Slf4j;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Slf4j
@Service
public class JsonPlaceholderDataService {

	private final RestClient restClient;

	private final PostService postService;

	private final CommentService commentService;

	public JsonPlaceholderDataService(RestClient.Builder clientBuilder,
			PostService postService,
			CommentService commentService) {
		// Use the pre-configured RestClient.Builder from HttpClientConfig
		// This already has HTTP/1.1 configuration to avoid concurrent streams issues
		this.restClient = clientBuilder
				.baseUrl("https://jsonplaceholder.typicode.com/")
				.build();
		this.postService = postService;
		this.commentService = commentService;
	}

	/**
	 * Fetch all posts and comments from external API and store in database
	 * This method is safe for concurrent calls - it only adds data, doesn't delete
	 */
	public List<PostWComments> fetchAndStoreAllData() {
		log.info("Starting data fetch and store operation on thread: {}", Thread.currentThread());
		
		// Step 1: Fetch all data from web service using DTOs
		List<PostWCommentsDto> postWCommentsDtoList = fetchAllDataFromWebService();

		if (postWCommentsDtoList.isEmpty()) {
			log.warn("No data retrieved from external API");
			return List.of();
		}

		// Step 2: Process each post with its comments one at a time
		List<PostWComments> result = postWCommentsDtoList.stream()
				.map(this::savePostWithComments)
				.toList();

		log.info("Completed data fetch and store operation on thread: {}", Thread.currentThread());
		return result;
	}
	
	/**
	 * Clear all existing data from database
	 * Separate method for admin/maintenance operations
	 */
	public void clearAllData() {
		log.info("Clearing all data from database");
		commentService.deleteAllComments();
		postService.deleteAllPosts();
		log.info("All data cleared from database");
	}
	
	/**
	 * Refresh all data: clear existing and fetch new
	 * Use this sparingly, preferably only during application startup or admin operations
	 */
	public List<PostWComments> refreshAllData() {
		log.info("Starting full data refresh operation");
		clearAllData();
		return fetchAndStoreAllData();
	}

	/**
	 * Save a single post and its comments to database
	 */
	private PostWComments savePostWithComments(PostWCommentsDto dto) {
		// Save post to database first
		Post postToSave = PostMapper.toEntity(dto.post());
		Post savedPost = postService.savePost(postToSave);

		// Save comments using the database-generated post ID
		if (!dto.comments().isEmpty()) {
			List<Comment> commentsToSave = dto.comments().stream()
					.map(commentDto -> CommentMapper.toEntity(commentDto, savedPost.getId()))
					.toList();

			List<Comment> savedComments = commentService.saveComments(commentsToSave);
			return new PostWComments(savedPost, savedComments);
		}
		else {
			return new PostWComments(savedPost, List.of());
		}
	}

	/**
	 * Fetch all posts and their comments from web service
	 */
	private List<PostWCommentsDto> fetchAllDataFromWebService() {
		// Fetch all posts
		List<PostDto> postDtoList = restClient
				.get()
				.uri("/posts")
				.retrieve()
				.body(new ParameterizedTypeReference<>() {});

		if (postDtoList == null || postDtoList.isEmpty()) {
			return List.of();
		}

		// For each post, fetch its comments
		return postDtoList.stream()
				.map(postDto -> {
					List<CommentDto> commentDtoList = restClient.get()
							.uri(uriBuilder -> uriBuilder
									.path("/posts/{id}/comments")
									.build(postDto.id()))
							.retrieve()
							.body(new ParameterizedTypeReference<>() {});

					return new PostWCommentsDto(
							postDto,
							commentDtoList != null ? commentDtoList : List.of()
					);
				})
				.toList();
	}
}