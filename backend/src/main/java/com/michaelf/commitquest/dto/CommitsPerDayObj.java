package com.michaelf.commitquest.dto;

import java.time.LocalDate;

public record CommitsPerDayObj(LocalDate date, Long commits) {
}