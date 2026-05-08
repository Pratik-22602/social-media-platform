package com.social.notification.model;

import java.io.Serializable;

public record PostCreatedEvent(Long postId, Long authorId, String authorName, String content) implements Serializable {
}
