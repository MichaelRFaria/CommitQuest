package com.michaelf.commitquest.util;

import com.fasterxml.jackson.annotation.JsonProperty;

public class GithubCommitDetailedJsonToObj {
    @JsonProperty("sha")
    private String githubCommitId;

    @JsonProperty("committer")
    private GithubCommitDetailedJsonToObj.Owner owner;

    public static class Owner {
        @JsonProperty("login")
        private String githubOwnerUsername;

        public String getGithubOwnerUsername() {
            return githubOwnerUsername;
        }
    }

    @JsonProperty("stats")
    private GithubCommitDetailedJsonToObj.Stats stats;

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

    public static class Commit {
        @JsonProperty("committer")
        private GithubCommitDetailedJsonToObj.Commit.Committer committer;

        public Committer getCommitter() {
            return committer;
        }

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
