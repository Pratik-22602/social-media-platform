package com.social.user.controller;

import com.social.user.model.UserProfile;
import com.social.user.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<List<UserProfile>> getUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserProfile> getUser(@PathVariable Long id) {
        UserProfile user = userService.getUser(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    @PostMapping("/{id}/follow/{followerId}")
    public ResponseEntity<Void> follow(@PathVariable Long id, @PathVariable Long followerId) {
        userService.follow(id, followerId);
        return ResponseEntity.noContent().build();
    }
}
