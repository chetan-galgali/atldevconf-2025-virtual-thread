package com.home.sbvirtualthread.entity;

public record Comment(Integer postId, Integer id, String name, String email, String body) {
}
