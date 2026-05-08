package com.social.post.service;

import com.social.post.model.CreatePostRequest;
import com.social.post.model.Post;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PostService {
    private final List<Post> posts = new CopyOnWriteArrayList<>();
    private final AtomicLong sequence = new AtomicLong(1000);

    public Post createPost(CreatePostRequest request) {
        Post post = new Post(
                sequence.incrementAndGet(),
                request.authorId() == null ? 1L : request.authorId(),
                request.authorName() == null ? "anonymous" : request.authorName(),
                request.content(),
                Instant.now()
        );
        posts.add(0, post);
        return post;
    }

    public List<Post> getPosts() {
        return new ArrayList<>(posts);
    }
}
