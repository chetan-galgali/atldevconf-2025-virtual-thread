package com.home.sbvirtualthread.post.service;

import com.home.sbvirtualthread.comment.entity.Comment;
import com.home.sbvirtualthread.comment.service.CommentService;
import com.home.sbvirtualthread.post.entity.Post;
import com.home.sbvirtualthread.post.entity.PostWComments;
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
        this.restClient = clientBuilder
                .baseUrl("https://jsonplaceholder.typicode.com/")
                .build();
        this.postService = postService;
        this.commentService = commentService;
    }
    
    /**
     * Fetch all posts and comments from external API and store in database
     */
    public List<PostWComments> fetchAndStoreAllData() {
        // Clear existing data from database
        commentService.deleteAllComments();
        postService.deleteAllPosts();
        log.info("Cleared all existing posts and comments from database");
        
        List<Post> postList = restClient
                .get()
                .uri("/posts")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

        if (postList == null) {
            log.warn("No posts retrieved from external API");
            return List.of();
        }

        // Save posts to database
        List<Post> savedPosts = postService.savePosts(postList);
        log.info("Saved {} posts to database", savedPosts.size());

        List<PostWComments> postWCommentsList = savedPosts.stream()
                .map(currentPost -> {
                    List<Comment> commentList = restClient.get()
                            .uri(uriBuilder -> uriBuilder
                                    .path("/posts/{id}/comments")
                                    .build(currentPost.getId()))
                            .retrieve()
                            .body(new ParameterizedTypeReference<>() {});
                    
                    if (commentList != null && !commentList.isEmpty()) {
                        // Set the postId for each comment to maintain relationship
                        commentList.forEach(comment -> comment.setPostId(currentPost.getId()));
                        // Save comments to database
                        List<Comment> savedComments = commentService.saveComments(commentList);
                        log.info("Saved {} comments for post ID {}", savedComments.size(), currentPost.getId());
                        return new PostWComments(currentPost, savedComments);
                    } else {
                        return new PostWComments(currentPost, List.of());
                    }
                })
                .toList();
        
        log.info("Successfully fetched and stored data for {} posts", postWCommentsList.size());
        return postWCommentsList;
    }
}