package com.social.post.model;

import java.time.Instant;

public class Post {
    private Long id;
    private Long authorId;
    private String authorName;
    private String content;
    private Instant createdAt;

    public Post() {
    }

    public Post(Long id, Long authorId, String authorName, String content, Instant createdAt) {
        this.id = id;
        this.authorId = authorId;
        this.authorName = authorName;
        this.content = content;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public String getContent() {
        return content;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
