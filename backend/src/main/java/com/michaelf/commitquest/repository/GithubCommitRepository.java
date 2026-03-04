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

    // given a date and a user, finds the number of commits by that user on that day
    Integer countGithubCommitsByCommittedAtEqualsAndUserEquals(LocalDate date, User user);

    // can't pass timeframe as a parameter into query so this is the solution i guess
    @NativeQuery("SELECT DATE_TRUNC('day', committed_at)::DATE as dates, COUNT(*) FROM commits WHERE user_id = ?1 GROUP BY dates ORDER BY dates LIMIT 30")
    List<CommitsPerDayObj> findGithubCommitByUserGroupByDay(Long user_id);

    @NativeQuery("SELECT DATE_TRUNC('week', committed_at)::DATE as dates, COUNT(*) FROM commits WHERE user_id = ?1 GROUP BY dates ORDER BY dates LIMIT 16")
    List<CommitsPerDayObj> findGithubCommitByUserGroupByWeek(Long user_id);

    @NativeQuery("SELECT DATE_TRUNC('month', committed_at)::DATE as dates, COUNT(*) FROM commits WHERE user_id = ?1 GROUP BY dates ORDER BY dates LIMIT 12")
    List<CommitsPerDayObj> findGithubCommitByUserGroupByMonth(Long user_id);

    @NativeQuery("SELECT r.github_repo_name, COUNT(*) FROM repos r, commits c WHERE r.id = c.github_repo_id AND DATE_TRUNC('day', c.committed_at) = DATE_TRUNC('day', CURRENT_DATE) AND c.user_id = ? GROUP BY r.github_repo_name ORDER BY r.github_repo_name")
    List<CommitsPerRepoObj> findGithubCommitByUserGroupByRepoAndDay(Long user_id);

    @NativeQuery("SELECT r.github_repo_name, COUNT(*) FROM repos r, commits c WHERE r.id = c.github_repo_id AND DATE_TRUNC('week', c.committed_at) = DATE_TRUNC('week', CURRENT_DATE) AND c.user_id = ? GROUP BY r.github_repo_name ORDER BY r.github_repo_name")
    List<CommitsPerRepoObj> findGithubCommitByUserGroupByRepoAndWeek(Long user_id);

    @NativeQuery("SELECT r.github_repo_name, COUNT(*) FROM repos r, commits c WHERE r.id = c.github_repo_id AND DATE_TRUNC('month', c.committed_at) = DATE_TRUNC('month', CURRENT_DATE) AND c.user_id = ? GROUP BY r.github_repo_name ORDER BY r.github_repo_name")
    List<CommitsPerRepoObj> findGithubCommitByUserGroupByRepoAndMonth(Long user_id);

    @NativeQuery("SELECT DATE_TRUNC('day', committed_at)::DATE as dates, SUM(points_awarded) FROM commits WHERE user_id = ? GROUP BY dates ORDER BY dates LIMIT 30")
    List<PointsPerDayObj> findPointsAwardedByUserGroupByDay(Long user_id);

    @NativeQuery("SELECT DATE_TRUNC('week', committed_at)::DATE as dates, SUM(points_awarded) FROM commits WHERE user_id = ? GROUP BY dates ORDER BY dates LIMIT 16")
    List<PointsPerDayObj> findPointsAwardedByUserGroupByWeek(Long user_id);

    @NativeQuery("SELECT DATE_TRUNC('month', committed_at)::DATE as dates, SUM(points_awarded) FROM commits WHERE user_id = ? GROUP BY dates ORDER BY dates LIMIT 12")
    List<PointsPerDayObj> findPointsAwardedByUserGroupByMonth(Long user_id);

    @NativeQuery("SELECT DATE_TRUNC('day', committed_at)::DATE as dates, SUM(additions), SUM(deletions) FROM commits WHERE user_id = ? GROUP BY dates ORDER BY dates LIMIT 30")
    List<CodePerDayObj> findAdditionsAndDeletionsAwardedByUserGroupByDay(Long user_id);

    @NativeQuery("SELECT DATE_TRUNC('week', committed_at)::DATE as dates, SUM(additions), SUM(deletions) FROM commits WHERE user_id = ? GROUP BY dates ORDER BY dates LIMIT 16")
    List<CodePerDayObj> findAdditionsAndDeletionsAwardedByUserGroupByWeek(Long user_id);

    @NativeQuery("SELECT DATE_TRUNC('month', committed_at)::DATE as dates, SUM(additions), SUM(deletions) FROM commits WHERE user_id = ? GROUP BY dates ORDER BY dates LIMIT 12")
    List<CodePerDayObj> findAdditionsAndDeletionsAwardedByUserGroupByMonth(Long user_id);
}
