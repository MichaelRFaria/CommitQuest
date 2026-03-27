package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.dto.LeaderboardItemObj;
import com.michaelf.commitquest.entity.User;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

// repository that handles database access with the User entity
public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByGithubId(String githubId);

    Integer countAllByTotalPointsGreaterThan(Integer points);

    @NativeQuery("SELECT github_username, total_points FROM users ORDER BY total_points DESC")
    List<LeaderboardItemObj> findAllUsernamesAndPointsOrderByPoints();
}
