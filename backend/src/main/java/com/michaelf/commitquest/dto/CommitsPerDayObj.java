package com.michaelf.commitquest.dto;

import java.time.LocalDate;

// helper object to convert returned database values into an object
public record CommitsPerDayObj(LocalDate date, Long commits) {
}