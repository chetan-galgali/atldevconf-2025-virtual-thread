package com.home.sbvirtualthread.post.dto;

import com.home.sbvirtualthread.comment.dto.CommentDto;
import java.util.List;

/**
 * DTO record representing Post with Comments data from external JSON API
 */
public record PostWCommentsDto(PostDto post, List<CommentDto> comments) {
}