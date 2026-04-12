package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.service.SyncService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// REST controller for handling all API requests for synchronisation
@RestController
@RequestMapping("/api/sync")
public class SyncController {
    private final SyncService syncService;

    public SyncController(SyncService syncService) {
        this.syncService = syncService;
    }

    // request for synchronising the user's GitHub commits with CommitQuest's database
    @RequestMapping("/sync-github-data")
    public void syncGithubData(Authentication authentication) {
        this.syncService.syncGithubData(authentication);
    }

    // request for checking if the user's GitHub commits are currently synchronizing
    @RequestMapping("/sync-status")
    public Boolean checkSyncStatus(Authentication authentication) {
        return this.syncService.checkSyncStatus(authentication);
    }
}
