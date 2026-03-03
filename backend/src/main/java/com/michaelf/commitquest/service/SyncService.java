package com.michaelf.commitquest.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

// spring boot service that handles all synchronisation logic
@Service
public class SyncService {

    private final GithubService githubService;

    public SyncService(GithubService githubService) {
        this.githubService = githubService;
    }

    // async as these methods can take a long time to execute (especially when a processing a user's repos/commits for the first time)
    // this is called on successful OAuth authentication, and we don't want our login redirect to wait for these operations
    @Async
    public void asyncGithubData(Authentication authentication) {
        githubService.processGithubRepositories(authentication);
        githubService.processGithubCommits(authentication);
    }

    // synchronous version of the above method for manual refresh by the user
    // otherwise the frontend won't rerender at the right time
    public void syncGithubData(Authentication authentication) {
        githubService.processGithubRepositories(authentication);
        githubService.processGithubCommits(authentication);
    }
}
