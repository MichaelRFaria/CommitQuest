package com.michaelf.commitquest.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="commits")
public class Commit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // SHA
    private String githubCommitId;

    private Integer additions;

    private Integer deletions;

    private Integer pointsAwarded;

    private LocalDate committedAt;

    @ManyToOne
    @JoinColumn(name="github_repo_id")
    private GithubRepo repo;

    private String githubOwnerName;

    protected Commit() {}

    public Commit(String githubCommitId, Integer additions, Integer deletions, Integer pointsAwarded, String committedAt) {
        this.githubCommitId = githubCommitId;
        this.additions = additions;
        this.deletions = deletions;
        this.pointsAwarded = pointsAwarded;
        this.committedAt = LocalDate.parse(committedAt.substring(0,10));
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
}
