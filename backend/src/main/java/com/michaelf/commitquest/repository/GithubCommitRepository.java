package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.GithubCommit;
import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.util.CommitsPerDayObj;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

// repository that handles database access with the GithubCommit entity
public interface GithubCommitRepository extends CrudRepository<GithubCommit, Long> {
    Optional<GithubCommit> findByGithubCommitId(String githubCommitId);

    @NativeQuery("SELECT committed_at, COUNT(*) FROM commits WHERE user_id = ? GROUP BY committed_at ORDER BY committed_at")
    List<CommitsPerDayObj> findGithubCommitByUserGroupByDay(Long user_id);

    // given a date and a user, finds the number of commits by that user on that day
    Integer countGithubCommitsByCommittedAtEqualsAndUserEquals(LocalDate date, User user);
}
