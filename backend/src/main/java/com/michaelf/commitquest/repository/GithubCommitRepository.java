package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.GithubCommit;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDate;
import java.util.Optional;

public interface GithubCommitRepository extends CrudRepository<GithubCommit, Long> {
    Optional<GithubCommit> findByGithubCommitId(String githubCommitId);

    Integer countGithubCommitsByCommittedAtEqualsAndGithubOwnerNameEquals(LocalDate date, String name);
}
