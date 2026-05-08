package com.social.media.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class MediaService {
    private final Map<String, String> files = new ConcurrentHashMap<>();

    public Map<String, String> upload(MultipartFile file) {
        String id = UUID.randomUUID().toString();
        files.put(id, file.getOriginalFilename());
        return Map.of("id", id, "name", file.getOriginalFilename(), "size", String.valueOf(file.getSize()));
    }
}
