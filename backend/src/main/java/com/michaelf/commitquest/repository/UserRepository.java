package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.User;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

// repository that handles database access with the User entity
public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByGithubId(String githubId);

    Integer countAllByTotalPointsGreaterThan(Integer points);
}
