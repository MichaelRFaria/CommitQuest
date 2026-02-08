package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.repository.GithubRepositoryRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/repos")
public class GithubRepositoryController {

    private final GithubRepositoryRepository githubRepositoryRepository;

    public GithubRepositoryController(GithubRepositoryRepository githubRepositoryRepository) {
        this.githubRepositoryRepository = githubRepositoryRepository;
    }
}
