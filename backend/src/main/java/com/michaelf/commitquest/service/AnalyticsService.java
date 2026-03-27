package com.michaelf.commitquest.service;

import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.repository.GithubCommitRepository;
import com.michaelf.commitquest.repository.UserRepository;
import com.michaelf.commitquest.dto.CodePerDayObj;
import com.michaelf.commitquest.dto.CommitsPerDayObj;
import com.michaelf.commitquest.dto.CommitsPerRepoObj;
import com.michaelf.commitquest.dto.PointsPerDayObj;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class AnalyticsService {

    public final UserRepository userRepository;
    public final GithubCommitRepository githubCommitRepository;

    public AnalyticsService(UserRepository userRepository, GithubCommitRepository githubCommitRepository) {
        this.userRepository = userRepository;
        this.githubCommitRepository = githubCommitRepository;
    }

    public List<CommitsPerDayObj> getCommitsPerDay(@AuthenticationPrincipal OAuth2User principal, String timeframe, Integer offset, Boolean onlyScoring) {
        User userInDb = getUser(principal);

        // todo userInDb can be null, this prevents NullPointerException, but isn't a good error flow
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

    public List<CommitsPerRepoObj> getCommitsPerRepoTruncated(@AuthenticationPrincipal OAuth2User principal, String timeframe, Boolean onlyScoring) {
        User userInDb = getUser(principal);

        // todo userInDb can be null, this prevents NullPointerException, but isn't a good error flow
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
                // temp
                    this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndDay(userInDb.getId(), onlyScoring);
        };
    }

    public List<CommitsPerRepoObj> getCommitsPerRepoSummed(@AuthenticationPrincipal OAuth2User principal, String timeframe, Integer offset, Boolean onlyScoring) {
        User userInDb = getUser(principal);

        // todo userInDb can be null, this prevents NullPointerException, but isn't a good error flow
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
                // temp
                    this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndDaySummed(userInDb.getId(), offset, onlyScoring);
        };
    }

    public List<PointsPerDayObj> getPointsPerDay(@AuthenticationPrincipal OAuth2User principal, String timeframe, Integer offset, Boolean onlyScoring) {
        User userInDb = getUser(principal);

        // todo userInDb can be null, this prevents NullPointerException, but isn't a good error flow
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
                // temp
                    this.githubCommitRepository.findPointsAwardedByUserGroupByDay(userInDb.getId(), offset, onlyScoring);
        };
    }

    public List<CodePerDayObj> getCodePerDay(@AuthenticationPrincipal OAuth2User principal, String timeframe, Integer offset, Boolean onlyScoring) {
        User userInDb = getUser(principal);

        // todo userInDb can be null, this prevents NullPointerException, but isn't a good error flow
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
                // temp
                    this.githubCommitRepository.findAdditionsAndDeletionsAwardedByUserGroupByDay(userInDb.getId(), offset, onlyScoring);
        };
    }

    public LocalDate getLastCommitDate(@AuthenticationPrincipal OAuth2User principal) {
        User userInDb = getUser(principal);

        // todo userInDb can be null, this prevents NullPointerException, but isn't a good error flow
        if (userInDb == null) {
            return null;
        }

        return this.githubCommitRepository.findLastGithubCommitByUser(userInDb.getId());
    }

    public Integer getUserRanking(@AuthenticationPrincipal OAuth2User principal) {
        User userInDb = getUser(principal);

        // todo userInDb can be null, this prevents NullPointerException, but isn't a good error flow
        if (userInDb == null) {
            return null;
        }

        return this.userRepository.countAllByTotalPointsGreaterThan(userInDb.getTotalPoints()) + 1;
    }

    private User getUser(@AuthenticationPrincipal OAuth2User principal) {
        if (principal == null) {
            System.out.println("principal is null, user is not authenticated");
            return null; // todo add better exit flow
        }

        String githubId = principal.getAttribute("id").toString();

        Optional<User> optUserInDb = this.userRepository.findByGithubId(githubId);

        // todo error handling
        return optUserInDb.orElse(null);
    }
}
