package com.home.sbvirtualthread.comment.mapper;

import com.home.sbvirtualthread.comment.dto.CommentDto;
import com.home.sbvirtualthread.comment.entity.Comment;

/**
 * Mapper utility for converting between Comment entities and DTOs
 */
public class CommentMapper {
    
    /**
     * Convert CommentDto from web service to Comment entity for database operations
     * Note: ID is not set, allowing database to generate it
     * postId parameter is the database-generated post ID, not the web service post ID
     */
    public static Comment toEntity(CommentDto commentDto, Integer databasePostId) {
        Comment comment = new Comment();
        comment.setPostId(databasePostId); // Use database-generated post ID
        comment.setName(commentDto.name());
        comment.setEmail(commentDto.email());
        comment.setBody(commentDto.body());
        // ID is intentionally not set - let database generate it
        return comment;
    }
    
    /**
     * Convert Comment entity to CommentDto
     */
    public static CommentDto toDto(Comment comment) {
        return new CommentDto(
                comment.getId(),
                comment.getPostId(),
                comment.getName(),
                comment.getEmail(),
                comment.getBody()
        );
    }
}