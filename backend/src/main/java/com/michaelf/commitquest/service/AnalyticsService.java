package com.michaelf.commitquest.service;

import com.michaelf.commitquest.dto.*;
import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.GithubCommitRepository;
import com.michaelf.commitquest.repository.UserRepository;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// spring boot service to handle all logic that requires retrieving analytics from the database
@Service
public class AnalyticsService {

    public final UserRepository userRepository;
    public final GithubCommitRepository githubCommitRepository;

    public AnalyticsService(UserRepository userRepository, GithubCommitRepository githubCommitRepository) {
        this.userRepository = userRepository;
        this.githubCommitRepository = githubCommitRepository;
    }

    // getting amount of commits in a given timeframe (by default per day)
    public List<CommitsPerDayObj> getCommitsPerDay(@AuthenticationPrincipal OAuth2User principal, String timeframe, Integer offset, Boolean onlyScoring) {
        User userInDb = getUser(principal);

        // userInDb can be null, this prevents NullPointerException, but isn't a good error flow
        if (userInDb == null) {
            return null;
        }

        return switch (timeframe) {
            case "daily" ->
                    this.githubCommitRepository.findGithubCommitByUserGroupByDay(userInDb.getId(), offset, onlyScoring);
            case "weekly" ->
                    this.githubCommitRepository.findGithubCommitByUserGroupByWeek(userInDb.getId(), offset, onlyScoring);
            case "monthly" ->
                    this.githubCommitRepository.findGithubCommitByUserGroupByMonth(userInDb.getId(), offset, onlyScoring);
            default ->
                // temp
                    this.githubCommitRepository.findGithubCommitByUserGroupByDay(userInDb.getId(), offset, onlyScoring);
        };
    }

    // getting amount of commits per repo for the current day/week/month
    public List<CommitsPerRepoObj> getCommitsPerRepoTruncated(@AuthenticationPrincipal OAuth2User principal, String timeframe, Boolean onlyScoring) {
        User userInDb = getUser(principal);

        // userInDb can be null, this prevents NullPointerException, but isn't a good error flow
        if (userInDb == null) {
            return null;
        }

        return switch (timeframe) {
            case "daily" ->
                    this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndDay(userInDb.getId(), onlyScoring);
            case "weekly" ->
                    this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndWeek(userInDb.getId(), onlyScoring);
            case "monthly" ->
                    this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndMonth(userInDb.getId(), onlyScoring);
            default ->
                //
                    this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndDay(userInDb.getId(), onlyScoring);
        };
    }

    // getting amount of commits per repo in a given timeframe
    public List<CommitsPerRepoObj> getCommitsPerRepoSummed(@AuthenticationPrincipal OAuth2User principal, String timeframe, Integer offset, Boolean onlyScoring) {
        User userInDb = getUser(principal);

        // userInDb can be null, this prevents NullPointerException, but isn't a good error flow
        if (userInDb == null) {
            return null;
        }

        return switch (timeframe) {
            case "daily" ->
                    this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndDaySummed(userInDb.getId(), offset, onlyScoring);
            case "weekly" ->
                    this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndWeekSummed(userInDb.getId(), offset, onlyScoring);
            case "monthly" ->
                    this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndMonthSummed(userInDb.getId(), offset, onlyScoring);
            default ->
                //
                    this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndDaySummed(userInDb.getId(), offset, onlyScoring);
        };
    }

    // getting amount of points attained in a given timeframe (by default per day)
    public List<PointsPerDayObj> getPointsPerDay(@AuthenticationPrincipal OAuth2User principal, String timeframe, Integer offset, Boolean onlyScoring) {
        User userInDb = getUser(principal);

        // userInDb can be null, this prevents NullPointerException, but isn't a good error flow
        if (userInDb == null) {
            return null;
        }

        return switch (timeframe) {
            case "daily" ->
                    this.githubCommitRepository.findPointsAwardedByUserGroupByDay(userInDb.getId(), offset, onlyScoring);
            case "weekly" ->
                    this.githubCommitRepository.findPointsAwardedByUserGroupByWeek(userInDb.getId(), offset, onlyScoring);
            case "monthly" ->
                    this.githubCommitRepository.findPointsAwardedByUserGroupByMonth(userInDb.getId(), offset, onlyScoring);
            default ->
                //
                    this.githubCommitRepository.findPointsAwardedByUserGroupByDay(userInDb.getId(), offset, onlyScoring);
        };
    }

    // getting amount of code written in a given timeframe (by default per day)
    public List<CodePerDayObj> getCodePerDay(@AuthenticationPrincipal OAuth2User principal, String timeframe, Integer offset, Boolean onlyScoring) {
        User userInDb = getUser(principal);

        // userInDb can be null, this prevents NullPointerException, but isn't a good error flow
        if (userInDb == null) {
            return null;
        }

        return switch (timeframe) {
            case "daily" ->
                    this.githubCommitRepository.findAdditionsAndDeletionsAwardedByUserGroupByDay(userInDb.getId(), offset, onlyScoring);
            case "weekly" ->
                    this.githubCommitRepository.findAdditionsAndDeletionsAwardedByUserGroupByWeek(userInDb.getId(), offset, onlyScoring);
            case "monthly" ->
                    this.githubCommitRepository.findAdditionsAndDeletionsAwardedByUserGroupByMonth(userInDb.getId(), offset, onlyScoring);
            default ->
                //
                    this.githubCommitRepository.findAdditionsAndDeletionsAwardedByUserGroupByDay(userInDb.getId(), offset, onlyScoring);
        };
    }

    // getting a given user's rank on the leaderboard
    public Integer getUserRanking(Long githubId) {
        Optional<User> optUserInDb = this.userRepository.findByGithubId(String.valueOf(githubId));

        return optUserInDb.map(user -> this.userRepository.countAllByTotalPointsGreaterThan(user.getTotalPoints()) + 1).orElse(null); // we are getting the amount of users with my points that the current user, so the user's ranking is that number plus 1
    }

    // getting n users on the leaderboard within a given timeframe
    public List<LeaderboardItemObj> getLeaderboardData(Integer offset) {
        return this.userRepository.findAllUsernamesAndPointsOrderByPoints(offset);
    }

    // getting list of commits made today
    public List<CommitLogItemObj> getCommitLogData(@AuthenticationPrincipal OAuth2User principal) {
        User userInDb = getUser(principal);

        // userInDb can be null, this prevents NullPointerException, but isn't a good error flow
        if (userInDb == null) {
            return null;
        }

        return this.githubCommitRepository.selectCommitLogDataByUser(userInDb.getId());
    }

    // getting amount of commits in a given user has made in total
    public Integer getCommitCountFromUser(Long githubId) {
        Optional<User> optUserInDb = this.userRepository.findByGithubId(String.valueOf(githubId));

        return optUserInDb.map(this.githubCommitRepository::countGithubCommitsByUser).orElse(null);
    }

    // getting amount of code a given user has written in total
    public CodeChangesObj getCodeChangeCountFromUser(Long githubId) {
        Optional<User> optUserInDb = this.userRepository.findByGithubId(String.valueOf(githubId));

        return optUserInDb.map(user -> this.githubCommitRepository.selectAdditionsAndDeletionsByUser(user.getId())).orElse(null);
    }

    // helper function to get a User object given an authentication token
    private User getUser(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            System.out.println("principal is null, user is not authenticated");
            return null; // todo could add better exit flow
        }

        String githubId = principal.getAttribute("id").toString();

        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        // todo could add better error handling
        return optUserInDb.orElse(null);
    }
}
