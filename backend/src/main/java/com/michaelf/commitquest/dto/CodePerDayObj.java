package com.michaelf.commitquest.dto;

import java.time.LocalDate;

public record CodePerDayObj(LocalDate date, Long additions, Long deletions) {
}