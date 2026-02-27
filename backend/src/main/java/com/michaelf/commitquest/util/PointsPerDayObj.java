package com.michaelf.commitquest.util;

import java.time.LocalDate;

public class PointsPerDayObj {
    private LocalDate date;
    private Long points;

    public PointsPerDayObj(LocalDate date, Long points) {
        this.date = date;
        this.points = points;
    }

    public LocalDate getDate() {
        return date;
    }

    public Long getPoints() {
        return points;
    }
}
