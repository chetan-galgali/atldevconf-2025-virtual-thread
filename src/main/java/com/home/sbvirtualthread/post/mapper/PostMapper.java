package com.home.sbvirtualthread.post.mapper;

import com.home.sbvirtualthread.post.dto.PostDto;
import com.home.sbvirtualthread.post.entity.Post;

/**
 * Mapper utility for converting between Post entities and DTOs
 */
public class PostMapper {
    
    /**
     * Convert PostDto from web service to Post entity for database operations
     * Note: ID is not set, allowing database to generate it
     */
    public static Post toEntity(PostDto postDto) {
        Post post = new Post();
        post.setUserId(postDto.userId());
        post.setTitle(postDto.title());
        post.setBody(postDto.body());
        // ID is intentionally not set - let database generate it
        return post;
    }
    
    /**
     * Convert Post entity to PostDto
     */
    public static PostDto toDto(Post post) {
        return new PostDto(
                post.getId(),
                post.getUserId(),
                post.getTitle(),
                post.getBody()
        );
    }
}