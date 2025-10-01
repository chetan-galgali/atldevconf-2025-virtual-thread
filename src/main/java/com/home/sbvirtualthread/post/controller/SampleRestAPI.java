package com.home.sbvirtualthread.post.controller;

import com.home.sbvirtualthread.post.entity.PostWComments;
import com.home.sbvirtualthread.post.service.JsonPlaceholderDataService;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@RestController
@RequestMapping("/")
class SampleRestAPI {
	private final JsonPlaceholderDataService dataService;

	public SampleRestAPI(JsonPlaceholderDataService dataService) {
		this.dataService = dataService;
	}
	
	@RequestMapping("/fetch-and-store-all")
	public List<PostWComments> hello() {
		log.info(Thread.currentThread().toString());
		return dataService.fetchAndStoreAllData();
	}
}