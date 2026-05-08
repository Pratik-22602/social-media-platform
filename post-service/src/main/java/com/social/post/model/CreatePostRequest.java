package com.social.post.model;

import jakarta.validation.constraints.NotBlank;

public record CreatePostRequest(
        @NotBlank(message = "content is required")
        String content,
        Long authorId,
        String authorName
) {
}
