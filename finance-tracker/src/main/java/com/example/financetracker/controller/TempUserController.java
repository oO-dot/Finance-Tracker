package com.example.financetracker.controller;

import com.example.financetracker.model.Role;
import com.example.financetracker.model.User;
import com.example.financetracker.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temp/users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TempUserController {

    final UserService userService;

    @PostMapping
    public User createUser(
            @RequestParam String email,
            @RequestParam String password
            ) {
        return userService.createUser(email, password, Role.USER);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

}
