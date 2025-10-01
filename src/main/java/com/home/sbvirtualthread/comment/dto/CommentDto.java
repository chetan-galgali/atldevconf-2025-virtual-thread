package com.home.sbvirtualthread.comment.dto;

/**
 * Record representing Comment data from external JSON API
 */
public record CommentDto(
        Integer id,
        Integer postId,
        String name,
        String email,
        String body
) {
}