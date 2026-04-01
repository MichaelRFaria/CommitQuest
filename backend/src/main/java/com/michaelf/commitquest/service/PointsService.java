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

    /*
     * 5 additions + 2 deletions = ~50 points
     * 30 additions + 10 deletions = ~110 points
     * 120 additions + 40 deletions = 210 points
     * 300 additions + 100 deletions = ~320 points
     * 1000 additions + 300 deletions = ~517 points
     * 10000 additions + 0 deletions = ~633 points
     * 20 additions + 200 deletions = ~170 points
     * 0 additions + 500 deletions = ~230 points
     * */

    public int calculateCommitPoints(User currentUser, Integer additions, Integer deletions) {
        int tuningConstant = 10;

        int baseCommitPoints = 10;
        double dailyScaling = calculateDailyScaling(currentUser);
        double streakMultiplier = calculateStreak(currentUser);

        double weightedTotalChanges = (additions * 3) + (deletions);
        int activityPoints = (int) Math.sqrt(weightedTotalChanges) * tuningConstant; // square root to introduce non-linearity and help discourage huge commits, and curb auto-generated code

        // soft cap to curb huge commits (like copy pasting and auto-generated project initialisation) from being awarded huge points
        // 500 points is equivalent of 750 additions and 250 deletions
        if (activityPoints > 500) {
            activityPoints = 500 + ((activityPoints - 500) / 10);
        }

        return (int) Math.floor((baseCommitPoints + activityPoints) * dailyScaling * streakMultiplier);
    }

    // method to check if the user still has a streak of committing, and returns the appropriate multiplier based on the streak length
    private double calculateStreak(User currentUser) {
        Streak streak = streakRepository.findStreakByUser(currentUser);

        // first we check if the streak needs to be incremented or reset
        LocalDate lastCommitDate = streak.getLastCommitDate();

        if (lastCommitDate.plusDays(1).equals(LocalDate.now())) { // if last commit date was yesterday, increment streak counter
            streak.incrementCurrentStreak();
            if (streak.getCurrentStreak() > streak.getLongestStreak()) { // if current streak is greater than the longest streak, set the longest streak to the current streak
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
        int commitsToday = githubCommitRepository.countGithubCommitsByCommittedAtEqualsAndUserEquals(LocalDate.now(), currentUser);

        if (commitsToday <= 5) {
            return 1;
        } else if (commitsToday <= 10) {
            return 0.5;
        } else {
            return 0.1;
        }
    }
}
