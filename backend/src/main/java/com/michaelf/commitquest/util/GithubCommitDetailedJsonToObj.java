package com.michaelf.commitquest.util;

import com.fasterxml.jackson.annotation.JsonProperty;

// Intermediary class to map GitHub API JSON data, from fetching a repository's commit, to an object, before mapping it to the entity.

public class GithubCommitDetailedJsonToObj {
    @JsonProperty("sha")
    private String githubCommitId;

    @JsonProperty("committer")
    private GithubCommitDetailedJsonToObj.Owner owner;

    // handles nested JSON field
    public static class Owner {
        @JsonProperty("login")
        private String githubOwnerUsername;

        public String getGithubOwnerUsername() {
            return githubOwnerUsername;
        }
    }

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

    public Owner getOwner() {
        return owner;
    }

    public Stats getStats() {
        return stats;
    }

    public Commit getCommit() {
        return commit;
    }
}
