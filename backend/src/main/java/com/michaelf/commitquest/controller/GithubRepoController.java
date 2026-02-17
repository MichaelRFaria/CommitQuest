package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.repository.GithubRepoRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// controller for handle HTTP requests for repositories
@RestController
@RequestMapping("/api/repos")
public class GithubRepoController {

    private final GithubRepoRepository githubRepoRepository;

    public GithubRepoController(GithubRepoRepository githubRepoRepository) {
        this.githubRepoRepository = githubRepoRepository;
    }
}
