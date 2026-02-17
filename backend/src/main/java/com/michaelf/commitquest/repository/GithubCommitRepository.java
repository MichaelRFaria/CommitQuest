package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.GithubCommit;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDate;
import java.util.Optional;

// repository that handles database access with the GithubCommit entity
public interface GithubCommitRepository extends CrudRepository<GithubCommit, Long> {
    Optional<GithubCommit> findByGithubCommitId(String githubCommitId);

    // given a date and a name, finds the number of commits by that user on that day
    Integer countGithubCommitsByCommittedAtEqualsAndGithubOwnerNameEquals(LocalDate date, String name);
}
