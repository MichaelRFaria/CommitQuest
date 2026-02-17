package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.Streak;
import com.michaelf.commitquest.entity.User;
import org.springframework.data.repository.CrudRepository;

// repository that handles database access with the GithubCommit entity
public interface StreakRepository extends CrudRepository<Streak, Long> {

    Streak findStreakByUser(User user);
}
