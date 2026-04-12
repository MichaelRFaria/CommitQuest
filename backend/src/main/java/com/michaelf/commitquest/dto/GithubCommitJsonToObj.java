package com.michaelf.commitquest.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

// helper object that maps the raw GitHub API JSON data, retrieved from fetching a repository's commit, to an object
public class GithubCommitJsonToObj {
    // we just need the SHA hash so that we can query the GitHub API for detailed information on the commit
    @JsonProperty("sha")
    private String shaValue;

    public String getShaValue() {
        return shaValue;
    }
}
