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

// REST controller for handling all API requests for user data
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final GithubRepoRepository githubRepoRepository;

    public UserController(UserRepository userRepository, GithubRepoRepository githubRepoRepository) {
        this.userRepository = userRepository;
        this.githubRepoRepository = githubRepoRepository;
    }

    // request for getting amount of users in registered to CommitQuest
    @GetMapping("/number-of-users")
    public Long getNumberOfUsers() {
        return this.userRepository.count();
    }

    // request for getting a specific user
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        Optional<User> optUserInDb = this.userRepository.findById(id);

        if (optUserInDb.isPresent()) {
            return ResponseEntity.ok(optUserInDb.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // request for getting the logged in user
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

    // request for resetting the logged-in user's account
    @PutMapping("/reset/me")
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

    // request for deleting the logged-in user's account
    @DeleteMapping("/delete/me")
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
}