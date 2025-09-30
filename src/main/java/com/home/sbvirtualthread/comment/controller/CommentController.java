package com.home.sbvirtualthread.comment.controller;

import com.home.sbvirtualthread.comment.entity.Comment;
import com.home.sbvirtualthread.comment.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
    
    private final CommentService commentService;
    
    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }
    
    @GetMapping
    public List<Comment> getAllComments() {
        return commentService.findAllComments();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentById(@PathVariable Integer id) {
        Optional<Comment> comment = commentService.findCommentById(id);
        return comment.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/post/{postId}")
    public List<Comment> getCommentsByPostId(@PathVariable Integer postId) {
        return commentService.findCommentsByPostId(postId);
    }
    
    @GetMapping("/post/{postId}/count")
    public Long getCommentsCountByPostId(@PathVariable Integer postId) {
        return commentService.countCommentsByPostId(postId);
    }
    
    @GetMapping("/email/{email}")
    public List<Comment> getCommentsByEmail(@PathVariable String email) {
        return commentService.findCommentsByEmail(email);
    }
    
    @GetMapping("/search")
    public List<Comment> searchCommentsByText(@RequestParam String text) {
        return commentService.findCommentsByBodyText(text);
    }
    
    @PostMapping
    public Comment createComment(@RequestBody Comment comment) {
        return commentService.saveComment(comment);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Comment> updateComment(@PathVariable Integer id, @RequestBody Comment comment) {
        if (!commentService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        comment.setId(id);
        return ResponseEntity.ok(commentService.updateComment(comment));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Integer id) {
        if (!commentService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }
}