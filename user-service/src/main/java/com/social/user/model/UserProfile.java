package com.social.user.model;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class UserProfile {
    private Long id;
    private String username;
    private String displayName;
    private final Set<Long> followers = ConcurrentHashMap.newKeySet();

    public UserProfile() {
    }

    public UserProfile(Long id, String username, String displayName) {
        this.id = id;
        this.username = username;
        this.displayName = displayName;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Set<Long> getFollowers() {
        return followers;
    }

    public void addFollower(Long followerId) {
        followers.add(followerId);
    }
}
