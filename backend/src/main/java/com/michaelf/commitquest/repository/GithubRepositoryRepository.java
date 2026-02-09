package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.GithubRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface GithubRepositoryRepository extends CrudRepository<GithubRepository, Long> {
    Optional<GithubRepository> findByGithubRepoId(String githubRepoId);
}
