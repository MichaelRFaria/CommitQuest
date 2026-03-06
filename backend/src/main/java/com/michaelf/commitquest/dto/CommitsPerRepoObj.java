package com.michaelf.commitquest.dto;

public class CommitsPerRepoObj {
    private String repo;
    private Long commits;

    public CommitsPerRepoObj(String repo, Long commits) {
        this.repo = repo;
        this.commits = commits;
    }


    public String getRepo() {
        return repo;
    }

    public Long getCommits() {
        return commits;
    }
}
