package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.service.GithubService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
public class OAuthController {

    private final GithubService githubService;

    public OAuthController(GithubService githubService) {
        this.githubService = githubService;
    }

    @GetMapping("/login-success")
    public ResponseEntity<?> loginSuccess(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            return ResponseEntity.status(401).build();
        }

        User user = githubService.processGithubUser(principal);
        return ResponseEntity.ok(user);
    }
}
