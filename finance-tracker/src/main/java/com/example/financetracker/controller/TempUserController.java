package com.example.financetracker.controller;

import com.example.financetracker.model.Role;
import com.example.financetracker.model.User;
import com.example.financetracker.repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temp/users")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TempUserController {
    final UserRepository userRepository;
    final PasswordEncoder passwordEncoder;

    @PostMapping
    public User createUser(@RequestParam String email, @RequestParam String password) {
        User user = new User(email, passwordEncoder.encode(password), Role.USER);
        return userRepository.save(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}