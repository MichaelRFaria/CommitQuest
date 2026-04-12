package com.michaelf.commitquest.dto;

// helper object to convert returned database values into an object
public record CommitLogItemObj(String shaHash, String repoName, Long additions, Long deletions, Long pointsAwarded) {
}
