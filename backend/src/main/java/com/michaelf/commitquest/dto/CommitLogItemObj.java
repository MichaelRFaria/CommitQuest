package com.michaelf.commitquest.dto;

public record CommitLogItemObj(String shaHash, String repoName, Long additions, Long deletions, Long pointsAwarded) {
}
