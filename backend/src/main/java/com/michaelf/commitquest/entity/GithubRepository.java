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

    private String github_repo_id;

    private String github_repo_name;

    private String github_owner_name;

    @ManyToOne
    @JoinColumn(name="user_id")
    private User user;

    private LocalDate created_at;

    // Hibernate no-args constructor requirement
    protected GithubRepository() {
    }

    public GithubRepository(String github_repo_id, String github_repo_name, String github_owner_name, User user, String created_at) {
        this.github_repo_id = github_repo_id;
        this.github_repo_name = github_repo_name;
        this.github_owner_name = github_owner_name;
        this.user = user;
        this.created_at = LocalDate.parse(created_at.substring(0,10));
    }

    public Long getId() {
        return id;
    }

    public String getGithubRepoId() {
        return github_repo_id;
    }

    public String getGithubRepoName() {
        return github_repo_name;
    }

    public void setGithubRepoName(String github_repo_name) {
        this.github_repo_name = github_repo_name;
    }

    public String getGithubOwnerName() {
        return github_owner_name;
    }

    public void setGithubOwnerName(String github_owner_name) {
        this.github_owner_name = github_owner_name;
    }

    public User getUser() {
        return user;
    }

    public LocalDate getCreatedAt() {
        return created_at;
    }
}
