package com.home.sbvirtualthread.comment.service;

import com.home.sbvirtualthread.comment.entity.Comment;
import com.home.sbvirtualthread.comment.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CommentService {
    
    private final CommentRepository commentRepository;
    
    @Autowired
    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }
    
    /**
     * Save a single comment
     */
    public Comment saveComment(Comment comment) {
        return commentRepository.save(comment);
    }
    
    /**
     * Save multiple comments
     */
    public List<Comment> saveComments(List<Comment> comments) {
        return commentRepository.saveAll(comments);
    }
    
    /**
     * Find comment by ID
     */
    @Transactional(readOnly = true)
    public Optional<Comment> findCommentById(Integer id) {
        return commentRepository.findById(id);
    }
    
    /**
     * Find all comments
     */
    @Transactional(readOnly = true)
    public List<Comment> findAllComments() {
        return commentRepository.findAll();
    }
    
    /**
     * Find comments by post ID
     */
    @Transactional(readOnly = true)
    public List<Comment> findCommentsByPostId(Integer postId) {
        return commentRepository.findByPostId(postId);
    }
    
    /**
     * Find comments by email
     */
    @Transactional(readOnly = true)
    public List<Comment> findCommentsByEmail(String email) {
        return commentRepository.findByEmail(email);
    }
    
    /**
     * Find comments by body text
     */
    @Transactional(readOnly = true)
    public List<Comment> findCommentsByBodyText(String text) {
        return commentRepository.findByBodyContainingIgnoreCase(text);
    }
    
    /**
     * Count comments by post ID
     */
    @Transactional(readOnly = true)
    public Long countCommentsByPostId(Integer postId) {
        return commentRepository.countCommentsByPostId(postId);
    }
    
    /**
     * Delete comment by ID
     */
    public void deleteComment(Integer id) {
        commentRepository.deleteById(id);
    }
    
    /**
     * Delete all comments
     */
    public void deleteAllComments() {
        commentRepository.deleteAll();
    }
    
    /**
     * Update comment
     */
    public Comment updateComment(Comment comment) {
        return commentRepository.save(comment);
    }
    
    /**
     * Check if comment exists
     */
    @Transactional(readOnly = true)
    public boolean existsById(Integer id) {
        return commentRepository.existsById(id);
    }
}