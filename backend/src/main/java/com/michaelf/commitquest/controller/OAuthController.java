package com.michaelf.commitquest.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth")
public class OAuthController {

    // this endpoint will: authenticate a user, get the oauth code, pass it to GithubService.java
    @GetMapping("/github")
    public ResponseEntity<String> githubLogin() {
        return ResponseEntity.ok("temp oauth github endpoint");
    }
}
