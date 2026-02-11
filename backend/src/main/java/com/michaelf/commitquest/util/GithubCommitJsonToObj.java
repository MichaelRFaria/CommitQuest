package com.michaelf.commitquest.util;

import com.fasterxml.jackson.annotation.JsonProperty;

// intermediary class to extract sha value from JSON array of commits
public class GithubCommitJsonToObj {
    @JsonProperty("sha")
    private String shaValue;

    public String getShaValue() {
        return shaValue;
    }
}
