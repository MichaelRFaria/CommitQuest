package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.GithubRepo;
import com.michaelf.commitquest.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

// repository that handles database access with the GithubRepo entity
public interface GithubRepoRepository extends CrudRepository<GithubRepo, Long> {
    Optional<GithubRepo> findByGithubRepoId(String githubRepoId);

    Optional<List<GithubRepo>> findGithubReposByUser(User user);

    @Transactional
        // needed to prevent jakarta.persistence.TransactionRequiredException
    void deleteAllByUserId(Long user_id);
}
