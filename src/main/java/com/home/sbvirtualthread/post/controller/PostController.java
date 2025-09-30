package com.home.sbvirtualthread.post.controller;

import com.home.sbvirtualthread.post.entity.Post;
import com.home.sbvirtualthread.post.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    
    private final PostService postService;
    
    public PostController(PostService postService) {
        this.postService = postService;
    }
    
    @GetMapping
    public List<Post> getAllPosts() {
        return postService.findAllPosts();
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Post> getPostById(@PathVariable Integer id) {
        Optional<Post> post = postService.findPostById(id);
        return post.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/{id}/with-comments")
    public ResponseEntity<Post> getPostWithComments(@PathVariable Integer id) {
        Post post = postService.findPostByIdWithComments(id);
        return post != null ? ResponseEntity.ok(post) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/user/{userId}")
    public List<Post> getPostsByUserId(@PathVariable Integer userId) {
        return postService.findPostsByUserId(userId);
    }
    
    @GetMapping("/search")
    public List<Post> searchPostsByTitle(@RequestParam String keyword) {
        return postService.findPostsByTitleKeyword(keyword);
    }
    
    @PostMapping
    public Post createPost(@RequestBody Post post) {
        return postService.savePost(post);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Post> updatePost(@PathVariable Integer id, @RequestBody Post post) {
        if (!postService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        post.setId(id);
        return ResponseEntity.ok(postService.updatePost(post));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePost(@PathVariable Integer id) {
        if (!postService.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        postService.deletePost(id);
        return ResponseEntity.noContent().build();
    }
}