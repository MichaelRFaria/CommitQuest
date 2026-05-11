package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

// REST controller for handling all API requests for streak data
@RestController
@RequestMapping("/api/streaks")
public class StreakController {

    public final UserRepository userRepository;

    public StreakController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // request for resetting the user's current streak
    @PutMapping("/reset/me")
    public ResponseEntity<User> resetStreak(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        String githubId = principal.getAttribute("id").toString();
        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        if (optUserInDb.isPresent()) {
            User user = optUserInDb.get();
            user.getStreak().setCurrentStreak(0);

            this.userRepository.save(user);

            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
