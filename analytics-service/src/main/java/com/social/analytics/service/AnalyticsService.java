package com.social.analytics.service;

import com.social.analytics.model.AnalyticsEvent;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {
    private final List<AnalyticsEvent> events = new CopyOnWriteArrayList<>();

    public void track(String type, String userId, String metadata) {
        events.add(new AnalyticsEvent(type, userId, metadata, Instant.now()));
    }

    public Map<String, Long> summary() {
        return events.stream().collect(Collectors.groupingBy(AnalyticsEvent::type, Collectors.counting()));
    }
}
