package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.dto.*;
import com.michaelf.commitquest.service.AnalyticsService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/analytics")
public class AnalyticsController {

    public final AnalyticsService analyticsService;

    public AnalyticsController(AnalyticsService analyticsService) {
        this.analyticsService = analyticsService;
    }

    @GetMapping("/commits-per-day")
    public List<CommitsPerDayObj> getCommitsPerDay(@AuthenticationPrincipal OAuth2User principal, @RequestParam String timeframe, @RequestParam Integer offset, @RequestParam Boolean only_scoring) {
        return analyticsService.getCommitsPerDay(principal, timeframe, offset, only_scoring);
    }

    @GetMapping("/commits-per-repo-truncated")
    public List<CommitsPerRepoObj> getCommitsPerRepoTruncated(@AuthenticationPrincipal OAuth2User principal, @RequestParam String timeframe, @RequestParam Boolean only_scoring) {
        return analyticsService.getCommitsPerRepoTruncated(principal, timeframe, only_scoring);
    }

    @GetMapping("/commits-per-repo-summed")
    public List<CommitsPerRepoObj> getCommitsPerRepoSummed(@AuthenticationPrincipal OAuth2User principal, @RequestParam String timeframe, @RequestParam Integer offset, @RequestParam Boolean only_scoring) {
        return analyticsService.getCommitsPerRepoSummed(principal, timeframe, offset, only_scoring);
    }

    @GetMapping("/points-per-day")
    public List<PointsPerDayObj> getPointsPerDay(@AuthenticationPrincipal OAuth2User principal, @RequestParam String timeframe, @RequestParam Integer offset, @RequestParam Boolean only_scoring) {
        return analyticsService.getPointsPerDay(principal, timeframe, offset, only_scoring);
    }

    @GetMapping("/code-per-day")
    public List<CodePerDayObj> getCodePerDay(@AuthenticationPrincipal OAuth2User principal, @RequestParam String timeframe, @RequestParam Integer offset, @RequestParam Boolean only_scoring) {
        return analyticsService.getCodePerDay(principal, timeframe, offset, only_scoring);
    }

    @GetMapping("/user-ranking")
    public Integer getUserRanking(@AuthenticationPrincipal OAuth2User principal) {
        return analyticsService.getUserRanking(principal);
    }

    @GetMapping("/leaderboard-data")
    public List<LeaderboardItemObj> getLeaderboardData(@RequestParam Integer offset) {
        return analyticsService.getLeaderboardData(offset);
    }

    @GetMapping("/number-of-commits")
    public Integer getCommitCountFromUser(@RequestParam Long githubId) {
        return analyticsService.getCommitCountFromUser(githubId);
    }

    @GetMapping("/number-of-code-changes")
    public CodeChangesObj getCodeChangeCountFromUser(@RequestParam Long githubId) {
        return analyticsService.getCodeChangeCountFromUser(githubId);
    }
}
