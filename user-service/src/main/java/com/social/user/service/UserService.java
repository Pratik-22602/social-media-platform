package com.social.user.service;

import com.social.user.model.UserProfile;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {
    private final Map<Long, UserProfile> users = new ConcurrentHashMap<>();

    public UserService() {
        users.put(1L, new UserProfile(1L, "alice", "Alice Johnson"));
        users.put(2L, new UserProfile(2L, "bob", "Bob Smith"));
        users.put(3L, new UserProfile(3L, "charlie", "Charlie Stone"));
    }

    public List<UserProfile> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public UserProfile getUser(Long id) {
        return users.get(id);
    }

    public void follow(Long userId, Long followerId) {
        UserProfile user = users.get(userId);
        if (user != null) {
            user.addFollower(followerId);
        }
    }
}
