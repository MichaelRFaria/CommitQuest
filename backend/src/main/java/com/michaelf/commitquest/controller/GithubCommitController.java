package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.repository.GithubCommitRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// controller for handle HTTP requests for commits
@RestController
@RequestMapping("/api/commits")
public class GithubCommitController {
    private final GithubCommitRepository githubCommitRepository;

    public GithubCommitController(GithubCommitRepository githubCommitRepository) {
        this.githubCommitRepository = githubCommitRepository;
    }
}
