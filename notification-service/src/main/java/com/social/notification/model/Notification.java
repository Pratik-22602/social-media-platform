package com.social.notification.model;

import java.time.Instant;

public class Notification {
    private Long id;
    private Long userId;
    private String message;
    private String type;
    private Instant createdAt;

    public Notification() {
    }

    public Notification(Long id, Long userId, String message, String type, Instant createdAt) {
        this.id = id;
        this.userId = userId;
        this.message = message;
        this.type = type;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getMessage() {
        return message;
    }

    public String getType() {
        return type;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
