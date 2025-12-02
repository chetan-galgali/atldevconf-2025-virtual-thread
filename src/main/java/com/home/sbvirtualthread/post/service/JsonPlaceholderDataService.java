package com.home.sbvirtualthread.post.service;

import com.home.sbvirtualthread.comment.dto.CommentDto;
import com.home.sbvirtualthread.comment.entity.Comment;
import com.home.sbvirtualthread.comment.mapper.CommentMapper;
import com.home.sbvirtualthread.comment.service.CommentService;
import com.home.sbvirtualthread.config.JsonPlaceholderClient;
import com.home.sbvirtualthread.post.dto.PostDto;
import com.home.sbvirtualthread.post.dto.PostWCommentsDto;
import com.home.sbvirtualthread.post.entity.Post;
import com.home.sbvirtualthread.post.entity.PostWComments;
import com.home.sbvirtualthread.post.mapper.PostMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class JsonPlaceholderDataService {

	private final JsonPlaceholderClient apiClient;

	private final PostService postService;

	private final CommentService commentService;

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
		// Fetch all posts using HTTP Exchange
		List<PostDto> postDtoList = apiClient.getAllPosts();

		if (postDtoList == null || postDtoList.isEmpty()) {
			return List.of();
		}

		// For each post, fetch its comments using HTTP Exchange
		return postDtoList.stream()
				.map(postDto -> {
					List<CommentDto> commentDtoList = apiClient.getCommentsForPost(postDto.id());

					return new PostWCommentsDto(
							postDto,
							commentDtoList != null ? commentDtoList : List.of()
					);
				})
				.toList();
	}
}