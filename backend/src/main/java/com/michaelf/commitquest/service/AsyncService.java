package com.michaelf.commitquest.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

// spring boot service that handles all logic that needs to be handled asynchronously
@Service
public class AsyncService {

    private final GithubService githubService;

    public AsyncService(GithubService githubService) {
        this.githubService = githubService;
    }

    // async as these methods can take a long time to execute (especially when a processing a user's repos/commits for the first time)
    // this is called on successful OAuth authentication, and we don't want our login redirect to wait for these operations
    @Async
    public void syncGithubData(Authentication authentication) {
        githubService.processGithubRepositories(authentication);
        githubService.processGithubCommits(authentication);
    }
}
