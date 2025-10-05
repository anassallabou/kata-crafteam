package com.kata.anassallabou.controller;

import com.kata.anassallabou.dto.UderDto;
import com.kata.anassallabou.entity.User;
import com.kata.anassallabou.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    @PostMapping
    public User create(@RequestBody UderDto body) {
        return userService.createUser(body.name(), body.email(), body.address(), body.city());
    }

    @GetMapping
    public List<com.kata.anassallabou.entity.User> all() {
        return userService.getAllUsers();
    }

    @GetMapping("/{userId}")
    public User one(@PathVariable Long userId) {
        return userService.getUser(userId);
    }
}
