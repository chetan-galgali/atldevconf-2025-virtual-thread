package com.home.sbvirtualthread.entity;

import java.util.List;

public record PostWComments(Post post, List<Comment> comments) {
}
