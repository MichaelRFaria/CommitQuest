package com.michaelf.commitquest.util;

import java.time.LocalDate;

public class CodePerDayObj {
    private LocalDate date;
    private Long additions;
    private Long deletions;

    public CodePerDayObj(LocalDate date, Long additions, Long deletions) {
        this.date = date;
        this.additions = additions;
        this.deletions = deletions;
    }

    public LocalDate getDate() {
        return date;
    }

    public Long getAdditions() {
        return additions;
    }

    public Long getDeletions() {
        return deletions;
    }
}