package com.social.notification.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class PostEventConsumer {

    private final NotificationService notificationService;
    private final SimpMessagingTemplate messagingTemplate;

    public PostEventConsumer(NotificationService notificationService, SimpMessagingTemplate messagingTemplate) {
        this.notificationService = notificationService;
        this.messagingTemplate = messagingTemplate;
    }

    @RabbitListener(queues = "notification.queue")
    public void onPostCreated(Map<String, Object> event) {
        Long authorId = event.get("authorId") == null ? 0L : Long.parseLong(event.get("authorId").toString());
        String authorName = event.get("authorName") == null ? "unknown" : event.get("authorName").toString();

        for (long userId = 1L; userId <= 3L; userId++) {
            if (userId == authorId) {
                continue;
            }
            var saved = notificationService.create(userId, authorName + " created a new post", "NEW_POST");
            messagingTemplate.convertAndSend("/topic/notifications/" + userId, saved);
        }
    }
}
