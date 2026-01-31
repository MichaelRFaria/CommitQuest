package com.michaelf.commitquest.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
// fixes reserved name issue
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long githubId;

    private String githubUsername;

    private String avatarUrl;

    private Integer totalPoints;

    private LocalDate createdAt;

    // Hibernate no-args constructor requirement
    protected User() {
    }

    public User(Long githubId, String githubUsername, String avatarUrl) {
        this.githubId = githubId;
        this.githubUsername = githubUsername;
        this.avatarUrl = avatarUrl;
        this.totalPoints = 0;
        this.createdAt = LocalDate.now();
    }

    public Long getId() {
        return id;
    }


    public Long getGithubId() {
        return githubId;
    }


    public String getGithubUsername() {
        return githubUsername;
    }

    public void setGithubUsername(String githubUsername) {
        this.githubUsername = githubUsername;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public Integer getTotalPoints() {
        return totalPoints;
    }

    public void setTotalPoints(Integer totalPoints) {
        this.totalPoints = totalPoints;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }
}
