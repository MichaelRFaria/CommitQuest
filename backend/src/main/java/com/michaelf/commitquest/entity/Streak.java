package com.michaelf.commitquest.entity;


import jakarta.persistence.*;

import java.time.LocalDate;

// database entity for a streak
@Entity
@Table(name = "streaks")
public class Streak {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer currentStreak;

    private Integer longestStreak;

    private LocalDate lastCommitDate;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Hibernate no-args constructor requirement
    protected Streak() {
    }

    public Streak(User user) {
        this.currentStreak = 0;
        this.longestStreak = 0;
        this.lastCommitDate = LocalDate.now().minusDays(1); // technically should initialise as null, but this works with all cases of incrementing a streak
        this.user = user;
    }

    public Integer getCurrentStreak() {
        return currentStreak;
    }

    public void setCurrentStreak(Integer currentStreak) {
        this.currentStreak = currentStreak;
    }

    public void resetCurrentStreak() {
        this.currentStreak = 1; // resets to one as we check on making a commit
        this.lastCommitDate = LocalDate.now();
    }

    public void incrementCurrentStreak() {
        this.currentStreak++;
        this.lastCommitDate = lastCommitDate.plusDays(1);
    }

    public Integer getLongestStreak() {
        return longestStreak;
    }

    public void setLongestStreak(Integer longestStreak) {
        this.longestStreak = longestStreak;
    }

    public LocalDate getLastCommitDate() {
        return lastCommitDate;
    }

    public void setLastCommitDate(LocalDate lastCommitDate) {
        this.lastCommitDate = lastCommitDate;
    }
}
