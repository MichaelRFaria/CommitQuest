package com.michaelf.commitquest.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
// fixes reserved name issue
@Table(name = "repos")
public class GithubRepository {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String githubRepoId;

    private String githubRepoName;

    private String githubOwnerName;

    @ManyToOne
    @JoinColumn(name="githubId")
    private User userId;

    private LocalDate createdAt;

    // Hibernate no-args constructor requirement
    protected GithubRepository() {
    }

    public GithubRepository(String githubRepoId, String githubRepoName, String githubOwnerName) {
        this.githubRepoId = githubRepoId;
        this.githubRepoName = githubRepoName;
        this.githubOwnerName = githubOwnerName;
        this.createdAt = LocalDate.now();
    }

    public Long getId() {
        return id;
    }

    public String getGithubRepoId() {
        return githubRepoId;
    }

    public String getGithubRepoName() {
        return githubRepoName;
    }

    public void setGithubRepoName(String githubRepoName) {
        this.githubRepoName = githubRepoName;
    }

    public String getGithubOwnerName() {
        return githubOwnerName;
    }

    public void setGithubOwnerName(String githubOwnerName) {
        this.githubOwnerName = githubOwnerName;
    }

    public User getUserId() {
        return userId;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }
}
