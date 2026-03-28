package com.michaelf.commitquest.dto;

public record LeaderboardItemObj(Long id, String username, String avatarUrl, Integer points, Long numOfCommits, Integer longestStreak, Integer currentStreak) {
}
