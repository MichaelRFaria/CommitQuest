package com.michaelf.commitquest.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

// helper object that maps the raw GitHub API JSON data, retrieved from fetching a commit's information, to an object
public class GithubCommitDetailedJsonToObj {
    @JsonProperty("sha")
    private String githubCommitId;

    @JsonProperty("stats")
    private GithubCommitDetailedJsonToObj.Stats stats;

    // handles nested JSON field
    public static class Stats {
        @JsonProperty("additions")
        private Integer additions;

        @JsonProperty("deletions")
        private Integer deletions;

        public Integer getAdditions() {
            return additions;
        }

        public Integer getDeletions() {
            return deletions;
        }
    }

    @JsonProperty("commit")
    private GithubCommitDetailedJsonToObj.Commit commit;

    // handles nested JSON field
    public static class Commit {
        @JsonProperty("committer")
        private GithubCommitDetailedJsonToObj.Commit.Committer committer;

        public Committer getCommitter() {
            return committer;
        }

        // handles nested JSON field
        public static class Committer {
            @JsonProperty("date")
            private String committedAt;

            public String getCommittedAt() {
                return committedAt;
            }
        }
    }

    public String getGithubCommitId() {
        return githubCommitId;
    }

    public Stats getStats() {
        return stats;
    }

    public Commit getCommit() {
        return commit;
    }
}
