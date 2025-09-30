package com.home.sbvirtualthread.post.repository;

import com.home.sbvirtualthread.post.entity.Post;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends ListCrudRepository<Post, Integer> {
    
    /**
     * Find all posts by user ID
     */
    List<Post> findByUserId(Integer userId);
    
    /**
     * Find posts by title containing a specific keyword (case-insensitive)
     */
    List<Post> findByTitleContainingIgnoreCase(String keyword);
    
    /**
     * Custom query to find posts with their comments count
     */
    @Query("SELECT p FROM Post p LEFT JOIN FETCH p.comments WHERE p.id = :postId")
    Post findByIdWithComments(@Param("postId") Integer postId);
}