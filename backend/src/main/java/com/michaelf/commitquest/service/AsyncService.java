package com.michaelf.commitquest.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AsyncService {

    private final GithubService githubService;

    public AsyncService(GithubService githubService) {
        this.githubService = githubService;
    }

    @Async
    public void syncGithubData(Authentication authentication) {
        githubService.processGithubRepositories(authentication);
        githubService.processGithubCommits(authentication);
    }
}
