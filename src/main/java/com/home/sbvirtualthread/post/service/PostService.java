package com.home.sbvirtualthread.post.service;

import com.home.sbvirtualthread.post.entity.Post;
import com.home.sbvirtualthread.post.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PostService {
    
    private final PostRepository postRepository;
    
    @Autowired
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }
    
    /**
     * Save a single post
     */
    public Post savePost(Post post) {
        return postRepository.save(post);
    }
    
    /**
     * Save multiple posts
     */
    public List<Post> savePosts(List<Post> posts) {
        return postRepository.saveAll(posts);
    }
    
    /**
     * Find post by ID
     */
    @Transactional(readOnly = true)
    public Optional<Post> findPostById(Integer id) {
        return postRepository.findById(id);
    }
    
    /**
     * Find post by ID with comments loaded
     */
    @Transactional(readOnly = true)
    public Post findPostByIdWithComments(Integer id) {
        return postRepository.findByIdWithComments(id);
    }
    
    /**
     * Find all posts
     */
    @Transactional(readOnly = true)
    public List<Post> findAllPosts() {
        return postRepository.findAll();
    }
    
    /**
     * Find posts by user ID
     */
    @Transactional(readOnly = true)
    public List<Post> findPostsByUserId(Integer userId) {
        return postRepository.findByUserId(userId);
    }
    
    /**
     * Find posts by title keyword
     */
    @Transactional(readOnly = true)
    public List<Post> findPostsByTitleKeyword(String keyword) {
        return postRepository.findByTitleContainingIgnoreCase(keyword);
    }
    
    /**
     * Delete post by ID
     */
    public void deletePost(Integer id) {
        postRepository.deleteById(id);
    }
    
    /**
     * Delete all posts
     */
    public void deleteAllPosts() {
        postRepository.deleteAll();
    }
    
    /**
     * Update post
     */
    public Post updatePost(Post post) {
        return postRepository.save(post);
    }
    
    /**
     * Check if post exists
     */
    @Transactional(readOnly = true)
    public boolean existsById(Integer id) {
        return postRepository.existsById(id);
    }
}