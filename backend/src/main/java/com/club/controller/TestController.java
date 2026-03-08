package com.club.controller;

import com.club.model.User;
import com.club.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TestController {

    @Autowired
    private UserService userService;

    @GetMapping("/api/test/pending-users")
    public List<User> getPendingUsers() {
        return userService.findByStatus(User.UserStatus.PENDING);
    }

    @GetMapping("/api/test/all-users")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }
}