package com.home.sbvirtualthread.post.mapper;

import com.home.sbvirtualthread.comment.mapper.CommentMapper;
import com.home.sbvirtualthread.post.dto.PostWCommentsDto;
import com.home.sbvirtualthread.post.entity.Post;
import com.home.sbvirtualthread.post.entity.PostWComments;

/**
 * Mapper utility for converting between PostWComments entities and DTOs
 */
public class PostWCommentsMapper {
    
    /**
     * Convert PostWCommentsDto to PostWComments entity using database-generated post ID
     */
    public static PostWComments toEntity(PostWCommentsDto dto, Post savedPost) {
        return new PostWComments(
                savedPost,
                dto.comments().stream()
                        .map(commentDto -> CommentMapper.toEntity(commentDto, savedPost.getId()))
                        .toList()
        );
    }
}