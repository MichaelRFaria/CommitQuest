package com.michaelf.commitquest.service;

import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.GithubCommitRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class PointsService {
    private final GithubCommitRepository githubCommitRepository;
    private boolean dailyScalingCapped = false; // once set to true, we no longer need to query the db, increasing performance (technically this won't reset if the application is left open and the day changes)

    public PointsService(GithubCommitRepository githubCommitRepository) {
        this.githubCommitRepository = githubCommitRepository;
    }

    public int calculateCommitPoints(User currentUser, Integer additions, Integer deletions) {
        int baseCommitPoints = 50;
        int additionsPoints = additions * 3;
        int deletionsPoints = deletions;
        double dailyScaling = dailyScalingCapped ? 0.1 : calculateDailyScaling(currentUser);
        double streakMultiplier = 1.0;

        return (int) Math.floor((baseCommitPoints + additionsPoints + deletionsPoints) * dailyScaling * streakMultiplier);
    }

    private void updateStreak() {

    }

    private double calculateDailyScaling(User currentUser) {
        int commitsToday = githubCommitRepository.countGithubCommitsByCommittedAtEqualsAndGithubOwnerNameEquals(LocalDate.now(), currentUser.getGithubUsername());

        if (commitsToday <= 5) {
            return 1;
        } else if (commitsToday <= 10) {
            return 0.5;
        } else {
            setDailyScalingCapped();
            return 0.1;
        }
    }

    private void setDailyScalingCapped() {
        dailyScalingCapped = true;
    }
}
