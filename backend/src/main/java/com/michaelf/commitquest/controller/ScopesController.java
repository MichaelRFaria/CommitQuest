package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.service.GithubService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// REST controller for handling all API requests for OAuth app scope data
@RestController
@RequestMapping("/api/scopes")
public class ScopesController {

    private final GithubService githubService;

    public ScopesController(GithubService githubService) {
        this.githubService = githubService;
    }

    // request for getting the list OAuth scopes (permissions) that the user has granted to CommitQuest
    @GetMapping("/get-scope")
    public String[] getScopes(Authentication authentication) {
        return this.githubService.getScopes(authentication);
    }
}
