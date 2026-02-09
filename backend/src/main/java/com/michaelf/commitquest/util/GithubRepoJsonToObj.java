package com.michaelf.commitquest.util;

import com.fasterxml.jackson.annotation.JsonProperty;

// Intermediary class to map GitHub API JSON data fetching a user's repository to an object, before mapping it to the entity.
// Prevents the GithubRepository entity from being relying on instantiation with JSON data.
public class GithubRepoJsonToObj {
    @JsonProperty("id")
    private String githubRepoId;

    @JsonProperty("name")
    private String githubRepoName;

    @JsonProperty("owner")
    private Owner owner;

    public static class Owner {
        @JsonProperty("login")
        private String githubOwnerName;

        @JsonProperty("id")
        private String userId;

        public String getGithubOwnerName() {
            return githubOwnerName;
        }

        public void setGithubOwnerName(String githubOwnerName) {
            this.githubOwnerName = githubOwnerName;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }
    }

    @JsonProperty("created_at")
    private String createdAt;

    public String getGithubRepoId() {
        return githubRepoId;
    }

    public void setGithubRepoId(String githubRepoId) {
        this.githubRepoId = githubRepoId;
    }

    public String getGithubRepoName() {
        return githubRepoName;
    }

    public void setGithubRepoName(String githubRepoName) {
        this.githubRepoName = githubRepoName;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }
}
