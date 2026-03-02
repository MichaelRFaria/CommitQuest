package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.service.AsyncService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/async")
public class AsyncController {
    private final AsyncService asyncService;

    public AsyncController(AsyncService asyncService) {
        this.asyncService = asyncService;
    }

    @RequestMapping("/sync-github-data")
    public void syncGithubData(Authentication authentication) {
        this.asyncService.syncGithubData(authentication);
    }
}
