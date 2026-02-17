package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.repository.StreakRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// controller for handle HTTP requests for streaks
@RestController
@RequestMapping("/api/streaks/")
public class StreakController {
    private final StreakRepository streakRepository;

    public StreakController(StreakRepository streakRepository) {
        this.streakRepository = streakRepository;
    }
}
