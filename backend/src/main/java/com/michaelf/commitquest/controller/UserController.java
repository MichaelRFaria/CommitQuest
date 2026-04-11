package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.GithubRepoRepository;
import com.michaelf.commitquest.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;
import java.util.Optional;

// controller for handle HTTP requests for users
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final GithubRepoRepository githubRepoRepository;

    public UserController(UserRepository userRepository, GithubRepoRepository githubRepoRepository) {
        this.userRepository = userRepository;
        this.githubRepoRepository = githubRepoRepository;
    }

    @GetMapping
    public Iterable<User> getAllUsers() {
        return this.userRepository.findAll();
    }

    @GetMapping("/number-of-users")
    public Long getNumberOfUsers() {
        return this.userRepository.count();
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
        String githubUsername = principal.getAttribute("login").toString();
        String avatarURL = principal.getAttribute("avatar_url").toString();
        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        if (optUserInDb.isPresent()) {
            // check if the user's username or avatar has changed
            User user = optUserInDb.get();
            if (!Objects.equals(user.getGithubUsername(), githubUsername)) {
                user.setGithubUsername(githubUsername);
            }
            if (!Objects.equals(user.getAvatarUrl(), avatarURL)) {
                user.setAvatarUrl(avatarURL);
            }
            this.userRepository.save(user);

            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/reset/me")
    public ResponseEntity<String> resetCurrentUser(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String githubId = principal.getAttribute("id").toString();
        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        if (optUserInDb.isPresent()) {
            User user = optUserInDb.get();
            user.setTotalPoints(0);
            user.getStreak().setLongestStreak(0);
            user.getStreak().resetCurrentStreak();
            user.getSyncStatus().setSyncCompleted(true);
            githubRepoRepository.deleteAllByUserId(user.getId());
            userRepository.save(user);

            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found.");
        }
    }

    @GetMapping("/delete/me")
    public ResponseEntity<String> deleteCurrentUser(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String githubId = principal.getAttribute("id").toString();
        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        if (optUserInDb.isPresent()) {
            User user = optUserInDb.get();
            userRepository.delete(user); // will delete user linked entities (streak, repos, commits) due to cascade on delete

            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found.");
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
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        if (this.userRepository.existsById(id)) {
            this.userRepository.deleteById(id);
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}