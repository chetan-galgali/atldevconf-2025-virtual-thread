package com.home.sbvirtualthread.config;

import com.home.sbvirtualthread.comment.dto.CommentDto;
import com.home.sbvirtualthread.post.dto.PostDto;

import java.util.List;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;


public interface JsonPlaceholderClient {
	@GetExchange("/posts")
	List<PostDto> getAllPosts();

	@GetExchange("/posts/{id}/comments")
	List<CommentDto> getCommentsForPost(@PathVariable Integer id);
}
