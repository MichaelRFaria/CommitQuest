package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.service.GithubService;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/api/scopes")
public class ScopesController {

    private final GithubService githubService;

    public ScopesController(GithubService githubService) {
        this.githubService = githubService;
    }

    @RequestMapping("/get-scope")
    public String[] getScopes(Authentication authentication) {
         return this.githubService.getScopes(authentication);
    }
}
