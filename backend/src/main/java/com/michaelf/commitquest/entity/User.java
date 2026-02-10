package com.michaelf.commitquest.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
// fixes reserved name issue
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String github_id;

    private String github_username;

    private String avatar_url;

    private Integer total_points;

    private LocalDate created_at;

    @OneToMany(mappedBy="user")
    private List<GithubRepository> repos;

    // Hibernate no-args constructor requirement
    protected User() {
    }

    public User(String github_id, String github_username, String avatar_url) {
        this.github_id = github_id;
        this.github_username = github_username;
        this.avatar_url = avatar_url;
        this.total_points = 0;
        this.created_at = LocalDate.now();
    }

    public Long getId() {
        return id;
    }


    public String getGithubId() {
        return github_id;
    }


    public String getGithubUsername() {
        return github_username;
    }

    public void setGithubUsername(String github_username) {
        this.github_username = github_username;
    }

    public String getAvatarUrl() {
        return avatar_url;
    }

    public void setAvatarUrl(String avatar_url) {
        this.avatar_url = avatar_url;
    }

    public Integer getTotalPoints() {
        return total_points;
    }

    public void setTotalPoints(Integer total_points) {
        this.total_points = total_points;
    }

    public LocalDate getCreatedAt() {
        return created_at;
    }

    public List<GithubRepository> getRepos() {
        return repos;
    }
}
