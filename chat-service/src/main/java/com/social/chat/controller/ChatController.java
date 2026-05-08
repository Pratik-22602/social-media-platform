package com.social.chat.controller;

import com.social.chat.model.ChatMessage;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {
    private final SimpMessagingTemplate messagingTemplate;

    public ChatController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat.send")
    public void send(ChatMessage message) {
        messagingTemplate.convertAndSendToUser(message.getTo(), "/queue/messages", message);
        messagingTemplate.convertAndSendToUser(message.getFrom(), "/queue/messages", message);
    }
}
