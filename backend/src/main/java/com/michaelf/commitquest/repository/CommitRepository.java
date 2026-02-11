package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.Commit;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface CommitRepository extends CrudRepository<Commit, Long> {
    Optional<Commit> findByGithubCommitId(String githubCommitId);
}
