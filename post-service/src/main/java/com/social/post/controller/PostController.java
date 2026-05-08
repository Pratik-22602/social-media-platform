package com.social.post.controller;

import com.social.post.config.RabbitConfig;
import com.social.post.model.CreatePostRequest;
import com.social.post.model.Post;
import com.social.post.service.PostService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import jakarta.validation.Valid;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/posts")
public class PostController {
    private final PostService postService;
    private final RabbitTemplate rabbitTemplate;

    public PostController(PostService postService, RabbitTemplate rabbitTemplate) {
        this.postService = postService;
        this.rabbitTemplate = rabbitTemplate;
    }

    @PostMapping
    @CircuitBreaker(name = "backendServices", fallbackMethod = "fallbackCreatePost")
    public ResponseEntity<Post> createPost(@Valid @RequestBody CreatePostRequest request) {
        Post post = postService.createPost(request);
        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE,
                RabbitConfig.ROUTING_KEY,
            Map.of(
                "postId", post.getId(),
                "authorId", post.getAuthorId(),
                "authorName", post.getAuthorName(),
                "content", post.getContent()
            )
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(post);
    }

    @GetMapping
    public ResponseEntity<List<Post>> getPosts() {
        return ResponseEntity.ok(postService.getPosts());
    }

    public ResponseEntity<Post> fallbackCreatePost(CreatePostRequest request, Throwable throwable) {
        Post fallback = new Post(0L, 0L, "system", "Post creation temporarily unavailable", null);
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(fallback);
    }
}
