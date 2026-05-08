package com.social.notification.service;

import com.social.notification.model.Notification;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class NotificationService {
    private final List<Notification> notifications = new CopyOnWriteArrayList<>();
    private final AtomicLong sequence = new AtomicLong(5000);

    public Notification create(Long userId, String message, String type) {
        Notification n = new Notification(sequence.incrementAndGet(), userId, message, type, java.time.Instant.now());
        notifications.add(0, n);
        return n;
    }

    public List<Notification> forUser(Long userId) {
        return notifications.stream().filter(n -> n.getUserId().equals(userId)).collect(Collectors.toCollection(ArrayList::new));
    }
}
