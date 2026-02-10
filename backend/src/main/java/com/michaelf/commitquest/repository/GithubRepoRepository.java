package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.GithubRepo;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface GithubRepoRepository extends CrudRepository<GithubRepo, Long> {
    Optional<GithubRepo> findByGithubRepoId(String githubRepoId);
}
