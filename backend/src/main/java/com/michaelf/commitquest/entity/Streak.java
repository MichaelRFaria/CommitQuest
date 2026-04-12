package com.michaelf.commitquest.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.time.LocalDate;

// database entity for a user's commit streak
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
    @JsonBackReference // prevents JSON objects from referencing each other in an infinite loop, which will prevent some fields form being initialised and probably (definitely) have other performance implications
    private User user;

    // Hibernate no-args constructor requirement
    protected Streak() {
    }

    public Streak(User user) {
        this.currentStreak = 0;
        this.longestStreak = 0;
        this.lastCommitDate = LocalDate.now().minusDays(1); // technically should initialise as null, but this is the best for all cases of handling a streak (also null will cause the incorrect date to be displayed in the frontend anyway)
        this.user = user;
    }

    public Integer getCurrentStreak() {
        return currentStreak;
    }

    public void setCurrentStreak(Integer currentStreak) {
        this.currentStreak = currentStreak;
    }

    public void resetCurrentStreak() {
        this.currentStreak = 0;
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
