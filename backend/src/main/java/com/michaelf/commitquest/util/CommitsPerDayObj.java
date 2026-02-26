package com.michaelf.commitquest.util;

import java.time.LocalDate;

public class CommitsPerDayObj {
    private LocalDate date;
    private Long commits;

    public CommitsPerDayObj(LocalDate date, Long commits) {
        this.date = date;
        this.commits = commits;
    }

    public LocalDate getDate() {
        return date;
    }

    public Long getCommits() {
        return commits;
    }
}
