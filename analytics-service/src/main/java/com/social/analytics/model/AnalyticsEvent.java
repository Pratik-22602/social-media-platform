package com.social.analytics.model;

import java.time.Instant;

public record AnalyticsEvent(String type, String userId, String metadata, Instant createdAt) {
}
