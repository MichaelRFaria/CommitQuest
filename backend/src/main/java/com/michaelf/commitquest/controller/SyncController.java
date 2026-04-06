package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.service.SyncService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sync")
public class SyncController {
    private final SyncService syncService;

    public SyncController(SyncService syncService) {
        this.syncService = syncService;
    }

    @RequestMapping("/sync-github-data")
    public void syncGithubData(Authentication authentication) {
        this.syncService.syncGithubData(authentication);
    }

    @RequestMapping("/sync-status")
    public Boolean checkSyncStatus(Authentication authentication) {
        return this.syncService.checkSyncStatus(authentication);
    }
}
