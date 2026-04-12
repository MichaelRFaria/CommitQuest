package com.michaelf.commitquest.dto;

// helper object to convert returned database values into an object
public record CommitsPerRepoObj(String repo, Long commits) {
}