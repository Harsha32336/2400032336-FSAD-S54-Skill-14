package com.klef.fsad.userauth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.userauth.entity.User;
import com.klef.fsad.userauth.repository.UserRepository;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    @Autowired
    private UserRepository repo;

    // Register API
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return repo.save(user);
    }

    // Login API
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {

        User u = repo.findByUsernameAndPassword(
                user.getUsername(),
                user.getPassword()
        );

        if (u != null) {
            return ResponseEntity.ok(u);
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Invalid credentials");
    }

    // Get Profile API
    @GetMapping("/user/{id}")
    public User getUser(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }
}