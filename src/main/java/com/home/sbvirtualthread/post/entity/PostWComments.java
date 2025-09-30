package com.home.sbvirtualthread.post.entity;

import com.home.sbvirtualthread.comment.entity.Comment;
import java.util.List;

public record PostWComments(Post post, List<Comment> comments) {
}