package com.michaelf.commitquest.entity;

import jakarta.persistence.*;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

// database entity for a GitHub commit
@Entity
@Table(name = "commits")
public class GithubCommit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // SHA hash for the commit
    private String githubCommitId;

    private Integer additions;

    private Integer deletions;

    private Integer pointsAwarded;

    @ManyToOne
    @JoinColumn(name = "github_repo_id")
    private GithubRepo repo;

    private String githubOwnerName;

    private LocalDate committedAt;

    // commits made before the user's account has been created (on this app) don't count
    private boolean isScoring;

    // Hibernate no-args constructor requirement
    protected GithubCommit() {
    }

    public GithubCommit(String githubCommitId, Integer additions, Integer deletions, Integer pointsAwarded, GithubRepo repo, String githubOwnerName, LocalDate committedAt, Boolean isScoring) {
        this.githubCommitId = githubCommitId;
        this.additions = additions;
        this.deletions = deletions;
        this.pointsAwarded = pointsAwarded;
        this.repo = repo;
        this.githubOwnerName = githubOwnerName;
        this.committedAt = committedAt;
        this.isScoring = isScoring;
    }

    public Long getId() {
        return id;
    }

    public String getGithubCommitId() {
        return githubCommitId;
    }

    public Integer getAdditions() {
        return additions;
    }

    public Integer getDeletions() {
        return deletions;
    }

    public Integer getPointsAwarded() {
        return pointsAwarded;
    }

    public LocalDate getCommittedAt() {
        return committedAt;
    }

    public GithubRepo getRepo() {
        return repo;
    }

    public String getGithubOwnerName() {
        return githubOwnerName;
    }

    public void setGithubOwnerName(String githubOwnerName) {
        this.githubOwnerName = githubOwnerName;
    }

    public boolean isScoring() {
        return isScoring;
    }
}
