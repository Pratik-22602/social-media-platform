package com.social.analytics.controller;

import com.social.analytics.service.AnalyticsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @PostMapping("/events")
    public ResponseEntity<Void> track(@RequestParam String type, @RequestParam String userId,
                                      @RequestParam(required = false, defaultValue = "") String metadata) {
        analyticsService.track(type, userId, metadata);
        return ResponseEntity.accepted().build();
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Long>> summary() {
        return ResponseEntity.ok(analyticsService.summary());
    }
}
