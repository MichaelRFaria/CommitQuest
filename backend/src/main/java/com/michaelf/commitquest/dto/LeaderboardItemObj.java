package com.michaelf.commitquest.dto;

// helper object to convert returned database values into an object
public record LeaderboardItemObj(Long id, String username, String avatarUrl, Integer points, Long numOfCommits, Integer longestStreak, Integer currentStreak) {
}
