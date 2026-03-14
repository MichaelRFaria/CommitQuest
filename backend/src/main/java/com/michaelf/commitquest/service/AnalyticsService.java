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

    public List<CommitsPerDayObj> getCommitsPerDay(@AuthenticationPrincipal OAuth2User principal, String timeframe, Integer offset) {
        User userInDb = getUser(principal);

        return switch (timeframe) {
            case "daily" -> this.githubCommitRepository.findGithubCommitByUserGroupByDay(userInDb.getId(), offset);
            case "weekly" -> this.githubCommitRepository.findGithubCommitByUserGroupByWeek(userInDb.getId(), offset);
            case "monthly" -> this.githubCommitRepository.findGithubCommitByUserGroupByMonth(userInDb.getId(), offset);
            default ->
                // temp
                    this.githubCommitRepository.findGithubCommitByUserGroupByDay(userInDb.getId(), offset);
        };
    }

    public List<CommitsPerRepoObj> getCommitsPerRepo(@AuthenticationPrincipal OAuth2User principal, String timeframe) {
        User userInDb = getUser(principal);

        return switch (timeframe) {
            case "daily" -> this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndDay(userInDb.getId());
            case "weekly" -> this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndWeek(userInDb.getId());
            case "monthly" -> this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndMonth(userInDb.getId());
            default ->
                // temp
                    this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndDay(userInDb.getId());
        };
    }

    public List<CommitsPerRepoObj> getCommitsPerRepoSummed(@AuthenticationPrincipal OAuth2User principal, String timeframe, Integer offset) {
        User userInDb = getUser(principal);

        return switch (timeframe) {
            case "daily" -> this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndDaySummed(userInDb.getId(), offset);
            case "weekly" -> this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndWeekSummed(userInDb.getId(), offset);
            case "monthly" -> this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndMonthSummed(userInDb.getId(), offset);
            default ->
                // temp
                    this.githubCommitRepository.findGithubCommitByUserGroupByRepoAndDaySummed(userInDb.getId(), offset);
        };
    }

    public List<PointsPerDayObj> getPointsPerDay(@AuthenticationPrincipal OAuth2User principal, String timeframe, Integer offset) {
        User userInDb = getUser(principal);

        return switch (timeframe) {
            case "daily" -> this.githubCommitRepository.findPointsAwardedByUserGroupByDay(userInDb.getId(), offset);
            case "weekly" -> this.githubCommitRepository.findPointsAwardedByUserGroupByWeek(userInDb.getId(), offset);
            case "monthly" -> this.githubCommitRepository.findPointsAwardedByUserGroupByMonth(userInDb.getId(), offset);
            default ->
                // temp
                    this.githubCommitRepository.findPointsAwardedByUserGroupByDay(userInDb.getId(), offset);
        };
    }

    public List<CodePerDayObj> getCodePerDay(@AuthenticationPrincipal OAuth2User principal, String timeframe, Integer offset) {
        User userInDb = getUser(principal);

        return switch (timeframe) {
            case "daily" ->
                    this.githubCommitRepository.findAdditionsAndDeletionsAwardedByUserGroupByDay(userInDb.getId(), offset);
            case "weekly" ->
                    this.githubCommitRepository.findAdditionsAndDeletionsAwardedByUserGroupByWeek(userInDb.getId(), offset);
            case "monthly" ->
                    this.githubCommitRepository.findAdditionsAndDeletionsAwardedByUserGroupByMonth(userInDb.getId(), offset);
            default ->
                // temp
                    this.githubCommitRepository.findAdditionsAndDeletionsAwardedByUserGroupByDay(userInDb.getId(), offset);
        };
    }

    public LocalDate getLastCommitDate(@AuthenticationPrincipal OAuth2User principal) {
        User userInDb = getUser(principal);

        return this.githubCommitRepository.findLastGithubCommitByUser(userInDb.getId());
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
