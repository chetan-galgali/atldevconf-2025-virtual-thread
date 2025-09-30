package com.home.sbvirtualthread.comment.repository;

import com.home.sbvirtualthread.comment.entity.Comment;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends ListCrudRepository<Comment, Integer> {
    
    /**
     * Find all comments by post ID
     */
    List<Comment> findByPostId(Integer postId);
    
    /**
     * Find comments by email
     */
    List<Comment> findByEmail(String email);
    
    /**
     * Find comments containing specific text in body (case-insensitive)
     */
    List<Comment> findByBodyContainingIgnoreCase(String text);
    
    /**
     * Custom query to count comments by post ID
     */
    @Query("SELECT COUNT(c) FROM Comment c WHERE c.postId = :postId")
    Long countCommentsByPostId(@Param("postId") Integer postId);
}