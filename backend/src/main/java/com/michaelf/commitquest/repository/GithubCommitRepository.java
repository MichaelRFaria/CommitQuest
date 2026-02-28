package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.entity.GithubCommit;
import com.michaelf.commitquest.entity.User;
import com.michaelf.commitquest.util.CodePerDayObj;
import com.michaelf.commitquest.util.CommitsPerDayObj;
import com.michaelf.commitquest.util.CommitsPerRepoObj;
import com.michaelf.commitquest.util.PointsPerDayObj;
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

    @NativeQuery("SELECT r.github_repo_name, COUNT(*) FROM repos r, commits c WHERE r.id = c.github_repo_id AND c.user_id = ? GROUP BY r.github_repo_name ORDER BY r.github_repo_name")
    List<CommitsPerRepoObj> findGithubCommitByUserGroupByRepo(Long user_id);

    @NativeQuery("SELECT committed_at, SUM(points_awarded) FROM commits WHERE user_id = ? GROUP BY committed_at ORDER BY committed_at")
    List<PointsPerDayObj> findPointsAwardedByUserGroupByDay(Long user_id);

    @NativeQuery("SELECT committed_at, SUM(additions), SUM(deletions) FROM commits WHERE user_id = ? GROUP BY committed_at ORDER BY committed_at")
    List<CodePerDayObj> findAdditionsAndDeletionsAwardedByUserGroupByDay(Long user_id);

    // given a date and a user, finds the number of commits by that user on that day
    Integer countGithubCommitsByCommittedAtEqualsAndUserEquals(LocalDate date, User user);
}
