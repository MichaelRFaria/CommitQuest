package com.michaelf.commitquest.service;

import com.michaelf.commitquest.entity.Streak;
import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.GithubCommitRepository;
import com.michaelf.commitquest.repository.StreakRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

// spring boot service that handles all logic to calculate points for a commit
@Service
public class PointsService {
    private final GithubCommitRepository githubCommitRepository;
    private final StreakRepository streakRepository;

    public PointsService(GithubCommitRepository githubCommitRepository, StreakRepository streakRepository) {
        this.githubCommitRepository = githubCommitRepository;
        this.streakRepository = streakRepository;
    }

    public int calculateCommitPoints(User currentUser, Integer additions, Integer deletions) {
        int baseCommitPoints = 50;
        int additionsPoints = additions * 3;
        int deletionsPoints = deletions;
        double dailyScaling = calculateDailyScaling(currentUser);
        double streakMultiplier = calculateStreak(currentUser);

        return (int) Math.floor((baseCommitPoints + additionsPoints + deletionsPoints) * dailyScaling * streakMultiplier);
    }

    // method to check if the user still has a streak of commiting, and returns the appropriate multiplier based on the streak length
    private double calculateStreak(User currentUser) {
        Streak streak = streakRepository.findStreakByUser(currentUser);

        // first we check if the streak needs to be incremented or reset
        LocalDate lastCommitDate = streak.getLastCommitDate();

        if (lastCommitDate.plusDays(1).equals(LocalDate.now())) { // if last commit date was yesterday, increment streak counter
            streak.incrementCurrentStreak();
            if (streak.getCurrentStreak() > streak.getLongestStreak()) { // if current streak is greater than longest streak, set longest streak to current streak
                streak.setLongestStreak(streak.getCurrentStreak());
            }
            streakRepository.save(streak);
            // we use else if, instead of else, as if the lastCommitDate is today, we don't increment or reset the streak.
        } else if (lastCommitDate.isBefore(LocalDate.now())) { // otherwise if the last commit date is any other day before today (any day before yesterday) reset the streak
            streak.resetCurrentStreak();
            streakRepository.save(streak);
        }

        // next we calculate the point multiplier
        int currentStreak = streak.getCurrentStreak();

        if (currentStreak <= 3) { // 1-3 days
            return 1;
        } else if (currentStreak <= 7) { // 4-7 days
            return 1.1;
        } else if (currentStreak <= 14) { // 8-14 days
            return 1.25;
        } else { // 15+ days
            return 1.5;
        }
    }

    // method to check the amount of commits the user has made today, and return an appropriate multiplier
    private double calculateDailyScaling(User currentUser) {
        int commitsToday = githubCommitRepository.countGithubCommitsByCommittedAtEqualsAndGithubOwnerNameEquals(LocalDate.now(), currentUser.getGithubUsername());

        if (commitsToday <= 5) {
            return 1;
        } else if (commitsToday <= 10) {
            return 0.5;
        } else {
            return 0.1;
        }
    }
}
