package com.michaelf.commitquest.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDate;

// database entity for a GitHub commit
@Entity
@Table(name = "commits")
public class GithubCommit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // SHA hash for the commit
    @Column(unique=true)
    private String githubCommitId;

    // lines of code added in a commit
    private Integer additions;

    // lines of code deleted in a commit
    private Integer deletions;

    private Integer pointsAwarded;

    @ManyToOne
    @JoinColumn(name = "github_repo_id")
    private GithubRepo repo;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference
    // prevents JSON objects from referencing each other in an infinite loop, which will prevent some fields form being initialised and probably (definitely) have other performance implications
    private User user;

    private LocalDate committedAt;

    // commits made before the user's account has been created (on this app) don't count
    private boolean isScoring;

    // Hibernate no-args constructor requirement
    protected GithubCommit() {
    }

    public GithubCommit(String githubCommitId, Integer additions, Integer deletions, Integer pointsAwarded, GithubRepo repo, User user, LocalDate committedAt, Boolean isScoring) {
        this.githubCommitId = githubCommitId;
        this.additions = additions;
        this.deletions = deletions;
        this.pointsAwarded = pointsAwarded;
        this.repo = repo;
        this.user = user;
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


    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public boolean isScoring() {
        return isScoring;
    }
}
