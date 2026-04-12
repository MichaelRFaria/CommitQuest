package com.michaelf.commitquest.service;

import com.michaelf.commitquest.entity.SyncStatus;
import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.SyncStatusRepository;
import com.michaelf.commitquest.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

// spring boot service that handles all synchronisation logic
@Service
public class SyncService {

    private final GithubService githubService;
    private final UserRepository userRepository;
    private final SyncStatusRepository syncStatusRepository;

    public SyncService(GithubService githubService, UserRepository userRepository, SyncStatusRepository syncStatusRepository) {
        this.githubService = githubService;
        this.userRepository = userRepository;
        this.syncStatusRepository = syncStatusRepository;
    }

    // method to sync the user's GitHub repositories and commits with CommitQuest
    public void syncGithubData(Authentication authentication) {
        if (checkSyncStatus(authentication)) { // prevent syncing when we are already in the middle of a previous sync request
            User user = getUser(authentication);
            // todo could potentially get stuck as sync in progress forever if db dies mid sync mitigated by account reset/deletion at least)
            markSyncStart(user);
            githubService.processGithubRepositories(authentication);
            githubService.processGithubCommits(authentication);
            markSyncFinish(user);
        }
    }

    // checking if the user's GitHub commits are currently synchronizing
    public Boolean checkSyncStatus(Authentication authentication) {
        User user = getUser(authentication);
        SyncStatus syncStatus = syncStatusRepository.findByUser(user);
        return syncStatus.getSyncCompleted();
    }

    // marking the start of the GitHub synchronisation
    public void markSyncStart(User user) {
        SyncStatus syncStatus = syncStatusRepository.findByUser(user);
        syncStatus.setSyncCompleted(false);
        syncStatusRepository.save(syncStatus);
    }

    // marking the end of the GitHub synchronisation
    public void markSyncFinish(User user) {
        SyncStatus syncStatus = syncStatusRepository.findByUser(user);
        syncStatus.setSyncCompleted(true);
        syncStatusRepository.save(syncStatus);
    }

    // helper method to get the user
    public User getUser(Authentication authentication) {
        if (authentication == null) {
            System.out.println("authentication is null, user is not authenticated");
            return null; // todo could add better exit flow
        }

        OAuth2User principal = ((OAuth2AuthenticationToken) authentication).getPrincipal();
        String githubId = principal.getAttribute("id").toString();
        return userRepository.findByGithubId(githubId).orElseThrow();
    }
}
