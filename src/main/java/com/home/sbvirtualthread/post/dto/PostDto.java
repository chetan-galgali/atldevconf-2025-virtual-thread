package com.home.sbvirtualthread.post.dto;

/**
 * Record representing Post data from external JSON API
 */
public record PostDto(
        Integer id,
        Integer userId,
        String title,
        String body
) {
}