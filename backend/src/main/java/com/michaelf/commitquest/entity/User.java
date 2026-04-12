package com.michaelf.commitquest.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

// database entity for a user
@Entity
// note: user is a reserved name
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true)
    private String githubId;

    private String githubUsername;

    private String avatarUrl;

    private Integer totalPoints;

    private LocalDate createdAt;

    @OneToMany(mappedBy = "user", cascade = CascadeType.REMOVE)
    @JsonManagedReference // prevents JSON objects from referencing each other in an infinite loop, which will prevent some fields form being initialised and probably (definitely) have other performance implications
    private List<GithubRepo> repos;

    @OneToMany(mappedBy = "user", cascade = CascadeType.REMOVE)
    @JsonManagedReference // prevents JSON objects from referencing each other in an infinite loop, which will prevent some fields form being initialised and probably (definitely) have other performance implications
    private List<GithubCommit> commits;

    @OneToOne(mappedBy = "user", cascade = CascadeType.REMOVE)
    @JsonManagedReference // prevents JSON objects from referencing each other in an infinite loop, which will prevent some fields form being initialised and probably (definitely) have other performance implications
    private Streak streak;

    @OneToOne(mappedBy = "user", cascade = CascadeType.REMOVE)
    @JsonManagedReference // prevents JSON objects from referencing each other in an infinite loop, which will prevent some fields form being initialised and probably (definitely) have other performance implications
    private SyncStatus syncStatus;

    // Hibernate no-args constructor requirement
    protected User() {
    }

    public User(String githubId, String githubUsername, String avatarUrl) {
        this.githubId = githubId;
        this.githubUsername = githubUsername;
        this.avatarUrl = avatarUrl;
        this.totalPoints = 0;
        this.createdAt = LocalDate.now();
    }

    public Long getId() {
        return id;
    }


    public String getGithubId() {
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

    public void addTotalPoints(Integer points) {
        this.totalPoints += points;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public List<GithubRepo> getRepos() {
        return repos;
    }

    public Streak getStreak() {
        return streak;
    }

    public SyncStatus getSyncStatus() {
        return syncStatus;
    }
}
