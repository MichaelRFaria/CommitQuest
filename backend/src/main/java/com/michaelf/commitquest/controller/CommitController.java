package com.michaelf.commitquest.controller;

import com.michaelf.commitquest.repository.CommitRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/commits")
public class CommitController {
    private final CommitRepository commitRepository;

    public CommitController(CommitRepository commitRepository) {
        this.commitRepository = commitRepository;
    }
}
