package com.michaelf.commitquest.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

// database entity for a GitHub repository
@Entity
@Table(name = "repos")
public class GithubRepo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String githubRepoId;

    private String githubRepoName;

    private String githubOwnerName;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference // prevents JSON objects from referencing each other in an infinite loop, which will prevent some fields form being initialised and probably (definitely) have other performance implications
    private User user;

    private LocalDate createdAt;

    // orphanRemoval attribute instead of cascade? (or combined)
    @OneToMany(mappedBy = "repo", cascade = CascadeType.REMOVE) // cascade used to delete all commits related to a repo, when a repo is deleted (prevents foreign key constraint error)
    private List<GithubCommit> commits;

    // Hibernate no-args constructor requirement
    protected GithubRepo() {
    }

    public GithubRepo(String githubRepoId, String githubRepoName, String githubOwnerName, User user, String createdAt) {
        this.githubRepoId = githubRepoId;
        this.githubRepoName = githubRepoName;
        this.githubOwnerName = githubOwnerName;
        this.user = user;
        this.createdAt = LocalDate.parse(createdAt.substring(0, 10));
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

    public User getUser() {
        return user;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }
}
