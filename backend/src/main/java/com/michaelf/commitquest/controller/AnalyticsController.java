package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.dto.*;
import com.michaelf.commitquest.service.AnalyticsService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// REST controller for handling all API requests for analytics data
@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    public final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    // request for getting amount of commits in a given timeframe (by default per day)
    @GetMapping("/commits-per-day")
    public List<CommitsPerDayObj> getCommitsPerDay(@AuthenticationPrincipal OAuth2User principal, @RequestParam String timeframe, @RequestParam Integer offset, @RequestParam Boolean only_scoring) {
        return analyticsService.getCommitsPerDay(principal, timeframe, offset, only_scoring);
    }

    // request for getting amount of commits per repo for the current day/week/month
    @GetMapping("/commits-per-repo-truncated")
    public List<CommitsPerRepoObj> getCommitsPerRepoTruncated(@AuthenticationPrincipal OAuth2User principal, @RequestParam String timeframe, @RequestParam Boolean only_scoring) {
        return analyticsService.getCommitsPerRepoTruncated(principal, timeframe, only_scoring);
    }

    // request for getting amount of commits per repo in a given timeframe
    @GetMapping("/commits-per-repo-summed")
    public List<CommitsPerRepoObj> getCommitsPerRepoSummed(@AuthenticationPrincipal OAuth2User principal, @RequestParam String timeframe, @RequestParam Integer offset, @RequestParam Boolean only_scoring) {
        return analyticsService.getCommitsPerRepoSummed(principal, timeframe, offset, only_scoring);
    }

    // request for getting amount of points attained in a given timeframe (by default per day)
    @GetMapping("/points-per-day")
    public List<PointsPerDayObj> getPointsPerDay(@AuthenticationPrincipal OAuth2User principal, @RequestParam String timeframe, @RequestParam Integer offset, @RequestParam Boolean only_scoring) {
        return analyticsService.getPointsPerDay(principal, timeframe, offset, only_scoring);
    }

    // request for getting amount of code written in a given timeframe (by default per day)
    @GetMapping("/code-per-day")
    public List<CodePerDayObj> getCodePerDay(@AuthenticationPrincipal OAuth2User principal, @RequestParam String timeframe, @RequestParam Integer offset, @RequestParam Boolean only_scoring) {
        return analyticsService.getCodePerDay(principal, timeframe, offset, only_scoring);
    }

    // request for getting a given user's rank on the leaderboard
    @GetMapping("/user-ranking/{id}")
    public Integer getUserRanking(@PathVariable Long id) {
        return analyticsService.getUserRanking(id);
    }

    // request for getting n users on the leaderboard within a given timeframe
    @GetMapping("/leaderboard-data")
    public List<LeaderboardItemObj> getLeaderboardData(@RequestParam Integer offset) {
        return analyticsService.getLeaderboardData(offset);
    }

    // request for getting list of commits made today
    @GetMapping("/commit-log-data")
    public List<CommitLogItemObj> getCommitLogData(@AuthenticationPrincipal OAuth2User principal) {
        return analyticsService.getCommitLogData(principal);
    }

    // request for getting amount of commits in a given user has made in total
    @GetMapping("/number-of-commits")
    public Integer getCommitCountFromUser(@RequestParam Long githubId) {
        return analyticsService.getCommitCountFromUser(githubId);
    }

    // request for getting amount of code a given user has written in total
    @GetMapping("/number-of-code-changes")
    public CodeChangesObj getCodeChangeCountFromUser(@RequestParam Long githubId) {
        return analyticsService.getCodeChangeCountFromUser(githubId);
    }
}
