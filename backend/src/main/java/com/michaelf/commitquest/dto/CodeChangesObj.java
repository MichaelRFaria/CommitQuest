package com.michaelf.commitquest.dto;

// helper object to convert returned database values into an object
public record CodeChangesObj(Long additions, Long deletions) {
}
