package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

// controller for handle HTTP requests for users
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public Iterable<User> getAllUsers() {
        return this.userRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        Optional<User> optUserInDb = this.userRepository.findById(id);

        if (optUserInDb.isPresent()) {
            return ResponseEntity.ok(optUserInDb.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/me")
    public ResponseEntity<User> getCurrentUser(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String githubId = principal.getAttribute("id").toString();
        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        if (optUserInDb.isPresent()) {
            return ResponseEntity.ok(optUserInDb.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        // No conditional as failing to save causes a runtime exception, which Spring catches and handles (throws HTTP 500 code).
        return ResponseEntity.status(HttpStatus.CREATED).body(this.userRepository.save(user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User newUser) {
        Optional<User> optUserInDb = this.userRepository.findById(id);

        if (optUserInDb.isPresent()) {
            User userInDb = optUserInDb.get();
            userInDb.setGithubUsername(newUser.getGithubUsername());
            userInDb.setAvatarUrl(newUser.getAvatarUrl());
            return ResponseEntity.ok(this.userRepository.save(userInDb));
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        if (this.userRepository.existsById(id)) {
            this.userRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}