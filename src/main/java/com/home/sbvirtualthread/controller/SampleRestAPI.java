package com.home.sbvirtualthread.controller;

import com.home.sbvirtualthread.entity.Comment;
import com.home.sbvirtualthread.entity.Post;
import com.home.sbvirtualthread.entity.PostWComments;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;

@Slf4j
@RestController
@RequestMapping("/")
class SampleRestAPI {
	private final RestClient restClient;

	public SampleRestAPI(RestClient.Builder clientBuilder) {
		this.restClient = clientBuilder
				.baseUrl("https://jsonplaceholder.typicode.com/")
				.build();


	}
	@RequestMapping("/hello")
	public List<PostWComments> hello() {
		List<Post> postList = restClient
				.get()
				.uri("/posts")
				.retrieve()
				.body(new ParameterizedTypeReference<>() {});

		List<PostWComments> postWCommentsList = postList.stream()
				.map(currentPost -> {
					List<Comment> commentList = restClient.get()
							.uri(uriBuilder -> uriBuilder
									.path("/posts/{id}/comments")
									.build(currentPost.id()))
							.retrieve()
							.body(new ParameterizedTypeReference<>() {});
					return new PostWComments(currentPost, commentList);
				})
				.toList();
		log.info(Thread.currentThread().toString());
		return postWCommentsList;
	}
}
