package com.michaelf.commitquest.entity;


import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name="streaks")
public class Streak {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer currentStreak;

    private Integer longestStreak;

    private LocalDate lastCommitDate;

    @OneToOne
    @JoinColumn(name="user_id")
    private User user;

    protected Streak() {}
    public Streak(User user) {
        this.currentStreak = 0;
        this.longestStreak = 0;
        this.lastCommitDate = null; // temp
        this.user = user;
    }

}
