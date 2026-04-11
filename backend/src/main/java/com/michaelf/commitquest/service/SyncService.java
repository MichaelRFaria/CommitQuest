package com.michaelf.commitquest.service;

import com.michaelf.commitquest.entity.SyncStatus;
import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.SyncStatusRepository;
import com.michaelf.commitquest.repository.UserRepository;
import org.springframework.scheduling.annotation.Async;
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

    // todo there is frontend auto sync (dashboard page mount/refresh) and manual sync (button) + backend auto sync (oauth login) - this is overly complicated and could mostly be handled in frontend at this point (however keeping the backend oauth success sync prevents extra api calls - makes frontend less complex)
    public SyncService(GithubService githubService, UserRepository userRepository, SyncStatusRepository syncStatusRepository) {
        this.githubService = githubService;
        this.userRepository = userRepository;
        this.syncStatusRepository = syncStatusRepository;
    }

    // async as these methods can take a long time to execute (especially when a processing a user's repos/commits for the first time)
    // this is called on successful OAuth authentication, and we don't want our login redirect to wait for these operations
    @Async
    public void asyncGithubData(Authentication authentication) {
        User user = getUser(authentication);
        markSyncStart(user);
        githubService.processGithubRepositories(authentication);
        githubService.processGithubCommits(authentication);
        markSyncFinish(user);
    }

    // synchronous version of the above method for manual refresh by the user
    // otherwise the frontend won't rerender at the right time (technically async in frontend)
    public void syncGithubData(Authentication authentication) {
        if (checkSyncStatus(authentication)) { // prevent manual syncing when we are already syncing
            User user = getUser(authentication);
            markSyncStart(user);
            githubService.processGithubRepositories(authentication);
            githubService.processGithubCommits(authentication);
            markSyncFinish(user);
        }
    }

    public Boolean checkSyncStatus(Authentication authentication) {
        User user = getUser(authentication);
        SyncStatus syncStatus = syncStatusRepository.findByUser(user);
        return syncStatus.getSyncCompleted();
    }

    // helper method to get the user
    // marking the start of an async synchronisation
    public void markSyncStart(User user) {
        SyncStatus syncStatus = syncStatusRepository.findByUser(user);
        syncStatus.setSyncCompleted(false);
        syncStatusRepository.save(syncStatus);
    }
    // marking the end of an async synchronisation

    public void markSyncFinish(User user) {
        SyncStatus syncStatus = syncStatusRepository.findByUser(user);
        syncStatus.setSyncCompleted(true);
        syncStatusRepository.save(syncStatus);
    }
    public User getUser(Authentication authentication) {
        if (authentication == null) {
            System.out.println("authentication is null, user is not authenticated");
            return null; // todo add better exit flow
        }

        OAuth2User principal = ((OAuth2AuthenticationToken) authentication).getPrincipal();
        String githubId = principal.getAttribute("id").toString();
        return userRepository.findByGithubId(githubId).orElseThrow();
    }
}
