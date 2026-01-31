package com.michaelf.commitquest.Controller;

import com.michaelf.commitquest.Entity.User;
import com.michaelf.commitquest.Repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/api/users")
    public Iterable<User> getAllUsers() {
        return this.userRepository.findAll();
    }

    @GetMapping("/api/users/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        Optional<User> optUserInDb = this.userRepository.findById(id);

        if (optUserInDb.isPresent()) {
            return ResponseEntity.ok(optUserInDb.get());
        } else {
            return  ResponseEntity.notFound().build();
        }

    }

    @PostMapping("/api/users")
    public ResponseEntity<User> addUser(@RequestBody User user) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.userRepository.save(user));
        // Failing to save causes a runtime exception, which Spring catches and handles (throws HTTP 500 code).
    }

    @PutMapping("/api/users/{id}")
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

    @DeleteMapping("/api/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        if (this.userRepository.existsById(id)) {
            this.userRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}