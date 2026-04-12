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

    // retrieving user information in order of total account points, to create the leaderboard
    @NativeQuery("SELECT u.id, u.github_username, u.avatar_url, u.total_points, COUNT(c.id), s.current_streak, s.longest_streak" +
            " FROM users u, commits c, streaks s" +
            " WHERE u.id = c.user_id AND u.id = s.user_id" +
            " GROUP BY u.id, u.github_username, u.avatar_url, u.total_points, s.current_streak, s.longest_streak ORDER BY total_points DESC LIMIT 10 OFFSET (?*10)")
    List<LeaderboardItemObj> findAllUsernamesAndPointsOrderByPoints(Integer offset);
}
