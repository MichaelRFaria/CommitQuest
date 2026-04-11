package com.michaelf.commitquest.repository;

import com.michaelf.commitquest.dto.*;
import com.michaelf.commitquest.entity.GithubCommit;
import com.michaelf.commitquest.entity.User;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.repository.CrudRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

// repository that handles database access with the GithubCommit entity
public interface GithubCommitRepository extends CrudRepository<GithubCommit, Long> {
    Optional<GithubCommit> findByGithubCommitId(String githubCommitId);

    Integer countGithubCommitsByUser(User user);

    // given a date and a user, finds the number of commits by that user on that day
    Integer countGithubCommitsByCommittedAtEqualsAndUserEquals(LocalDate date, User user);

    @NativeQuery("SELECT COALESCE(SUM(additions), 0) AS additions, COALESCE(SUM(deletions), 0) AS deletions FROM commits WHERE user_id = ?")
    CodeChangesObj selectAdditionsAndDeletionsByUser(Long user_id);

    @NativeQuery("SELECT c.github_commit_id, r.github_repo_name, CAST(COALESCE(SUM(c.additions), 0) AS BIGINT), CAST(COALESCE(SUM(c.deletions), 0) AS BIGINT), CAST(c.points_awarded AS BIGINT) FROM commits c, repos r WHERE c.user_id = ? AND c.committed_at = CURRENT_DATE AND c.github_repo_id = r.id GROUP BY c.github_commit_id, r.github_repo_name, c.points_awarded")
    List<CommitLogItemObj> selectCommitLogDataByUser(Long user_id);


    // can't pass timeframe as a parameter into query (params not allowed within functions maybe?) so having separate queries for each timeframe (day/week/month) is the solution for now

    // these queries are super long and there is probably a better way to do all of these, the important bits are:
    // generate a table of the last x (for now 31/16/12) days/weeks/months and left join these to our data, this allows us to get dates that may not exist in the table - generate_series(DATE_TRUNC('day', CURRENT_DATE) - INTERVAL '31 days', DATE_TRUNC('day', CURRENT_DATE), INTERVAL '1 day') as days(day) LEFT JOIN commits c ON DATE_TRUNC('day', c.committed_at) = days.day
    //          (e.g. we don't store that on 12/03/2026 the user made 0 commits, yet we need to show that on the 12/03/2026 the user made 0 commits)
    // if a date in the generated table has NULL values (there is no matching date in our db) then must set the values to 0 - COALESCE(COUNT(c.id), 0)
    // p.s technically there is no need to truncate the dates (for the daily versions) as it's all LocalDate (day is the smallest time unit), but it helps keep the queries similar
    @NativeQuery("SELECT (days.day)::DATE, COALESCE(COUNT(c.id), 0)" +
            " FROM generate_series(DATE_TRUNC('day', CURRENT_DATE) - INTERVAL '31 days' + (?2 * INTERVAL '31 days'), " +
            "DATE_TRUNC('day', CURRENT_DATE) + (?2 * INTERVAL '31 days'), INTERVAL '1 day') " +
            "as days(day) LEFT JOIN commits c ON DATE_TRUNC('day', c.committed_at) = days.day AND user_id = ?1 AND (?3 = FALSE OR c.is_scoring = TRUE) " +
            "GROUP BY days.day ORDER BY days.day")
    List<CommitsPerDayObj> findGithubCommitByUserGroupByDay(Long user_id, Integer offset, Boolean onlyScoring);

    @NativeQuery("SELECT (weeks.week)::DATE, COALESCE(COUNT(c.id), 0) " +
            "FROM generate_series(DATE_TRUNC('week', CURRENT_DATE) - INTERVAL '15 weeks' + (?2 * INTERVAL '16 weeks'), " +
            "DATE_TRUNC('week', CURRENT_DATE) + (INTERVAL '1 week' - INTERVAL '1 day') + (?2 * INTERVAL '16 weeks'), INTERVAL '1 week')" +
            " as weeks(week) LEFT JOIN commits c ON DATE_TRUNC('week', c.committed_at) = weeks.week AND user_id = ?1 AND (?3 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY weeks.week ORDER BY weeks.week")
    List<CommitsPerDayObj> findGithubCommitByUserGroupByWeek(Long user_id, Integer offset, Boolean onlyScoring);

    @NativeQuery("SELECT (months.month)::DATE, COALESCE(COUNT(c.id), 0)" +
            " FROM generate_series(DATE_TRUNC('month', CURRENT_DATE) - INTERVAL '11 months' + (?2 * INTERVAL '12 months')," +
            " DATE_TRUNC('month', CURRENT_DATE) + (INTERVAL '1 month' - INTERVAL '1 day') + (?2 * INTERVAL '12 months'), INTERVAL '1 month')" +
            " as months(month) LEFT JOIN commits c ON DATE_TRUNC('month', c.committed_at) = months.month AND user_id = ?1 AND (?3 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY months.month ORDER BY months.month")
    List<CommitsPerDayObj> findGithubCommitByUserGroupByMonth(Long user_id, Integer offset, Boolean onlyScoring);

    @NativeQuery("SELECT r.github_repo_name, COUNT(*)" +
            " FROM repos r, commits c" +
            " WHERE r.id = c.github_repo_id AND DATE_TRUNC('day', c.committed_at) = DATE_TRUNC('day', CURRENT_DATE) AND c.user_id = ?1 AND (?2 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY r.github_repo_name ORDER BY r.github_repo_name")
    List<CommitsPerRepoObj> findGithubCommitByUserGroupByRepoAndDay(Long user_id, Boolean onlyScoring);

    @NativeQuery("SELECT r.github_repo_name, COUNT(*)" +
            " FROM repos r, commits c" +
            " WHERE r.id = c.github_repo_id AND DATE_TRUNC('week', c.committed_at) = DATE_TRUNC('week', CURRENT_DATE) AND c.user_id = ?1 AND (?2 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY r.github_repo_name ORDER BY r.github_repo_name")
    List<CommitsPerRepoObj> findGithubCommitByUserGroupByRepoAndWeek(Long user_id, Boolean onlyScoring);

    @NativeQuery("SELECT r.github_repo_name, COUNT(*)" +
            " FROM repos r, commits c" +
            " WHERE r.id = c.github_repo_id AND DATE_TRUNC('month', c.committed_at) = DATE_TRUNC('month', CURRENT_DATE) AND c.user_id = ?1 AND (?2 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY r.github_repo_name ORDER BY r.github_repo_name")
    List<CommitsPerRepoObj> findGithubCommitByUserGroupByRepoAndMonth(Long user_id, Boolean onlyScoring);

    @NativeQuery("SELECT r.github_repo_name, COUNT(*)" +
            " FROM repos r, commits c " +
            "WHERE r.id = c.github_repo_id AND DATE_TRUNC('day', c.committed_at) BETWEEN (DATE_TRUNC('day', CURRENT_DATE) - INTERVAL '31 days' + (?2 * INTERVAL '31 days'))" +
            " AND (DATE_TRUNC('day', CURRENT_DATE) + (?2 * INTERVAL '31 days')) AND c.user_id = ?1 AND (?3 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY r.github_repo_name ORDER BY r.github_repo_name")
    List<CommitsPerRepoObj> findGithubCommitByUserGroupByRepoAndDaySummed(Long user_id, Integer offset, Boolean onlyScoring);

    @NativeQuery("SELECT r.github_repo_name, COUNT(*)" +
            " FROM repos r, commits c" +
            " WHERE r.id = c.github_repo_id AND DATE_TRUNC('week', c.committed_at) BETWEEN (DATE_TRUNC('week', CURRENT_DATE) - INTERVAL '15 weeks' + (?2 * INTERVAL '16 weeks'))" +
            " AND (DATE_TRUNC('week', CURRENT_DATE) + (INTERVAL '1 week' - INTERVAL '1 day') + (?2 * INTERVAL '16 weeks')) AND c.user_id = ?1 AND (?3 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY r.github_repo_name ORDER BY r.github_repo_name")
    List<CommitsPerRepoObj> findGithubCommitByUserGroupByRepoAndWeekSummed(Long user_id, Integer offset, Boolean onlyScoring);

    @NativeQuery("SELECT r.github_repo_name, COUNT(*)" +
            " FROM repos r, commits c" +
            " WHERE r.id = c.github_repo_id AND DATE_TRUNC('month', c.committed_at) BETWEEN (DATE_TRUNC('month', CURRENT_DATE) - INTERVAL '11 months' + (?2 * INTERVAL '12 months'))" +
            " AND (DATE_TRUNC('day', CURRENT_DATE) + (?2 * INTERVAL '12 months')) AND c.user_id = ?1 AND (?3 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY r.github_repo_name ORDER BY r.github_repo_name")
    List<CommitsPerRepoObj> findGithubCommitByUserGroupByRepoAndMonthSummed(Long user_id, Integer offset, Boolean onlyScoring);

    @NativeQuery("SELECT (days.day)::DATE, COALESCE(SUM(c.points_awarded), 0)" +
            " FROM generate_series(DATE_TRUNC('day', CURRENT_DATE) - INTERVAL '31 days' + (?2 * INTERVAL '31 days')," +
            " DATE_TRUNC('day', CURRENT_DATE) + (?2 * INTERVAL '31 days'), INTERVAL '1 day')" +
            " as days(day) LEFT JOIN commits c ON DATE_TRUNC('day', c.committed_at) = days.day AND user_id = ?1 AND (?3 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY days.day ORDER BY days.day")
    List<PointsPerDayObj> findPointsAwardedByUserGroupByDay(Long user_id, Integer offset, Boolean onlyScoring);

    @NativeQuery("SELECT (weeks.week)::DATE, COALESCE(SUM(c.points_awarded), 0)" +
            " FROM generate_series(DATE_TRUNC('week', CURRENT_DATE) - INTERVAL '15 weeks' + (?2 * INTERVAL '16 weeks')," +
            " DATE_TRUNC('week', CURRENT_DATE) + (INTERVAL '1 week' - INTERVAL '1 day') + (?2 * INTERVAL '16 weeks'), INTERVAL '1 week')" +
            " as weeks(week) LEFT JOIN commits c ON DATE_TRUNC('week', c.committed_at) = weeks.week AND user_id = ?1 AND (?3 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY weeks.week ORDER BY weeks.week")
    List<PointsPerDayObj> findPointsAwardedByUserGroupByWeek(Long user_id, Integer offset, Boolean onlyScoring);

    @NativeQuery("SELECT (months.month)::DATE, COALESCE(SUM(c.points_awarded), 0)" +
            " FROM generate_series(DATE_TRUNC('month', CURRENT_DATE) - INTERVAL '11 months' + (?2 * INTERVAL '12 months')," +
            " DATE_TRUNC('month', CURRENT_DATE) + (INTERVAL '1 month' - INTERVAL '1 day') + (?2 * INTERVAL '12 months'), INTERVAL '1 month')" +
            " as months(month) LEFT JOIN commits c ON DATE_TRUNC('month', c.committed_at) = months.month AND user_id = ?1 AND (?3 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY months.month ORDER BY months.month")
    List<PointsPerDayObj> findPointsAwardedByUserGroupByMonth(Long user_id, Integer offset, Boolean onlyScoring);

    @NativeQuery("SELECT (days.day)::DATE, COALESCE(SUM(c.additions), 0), COALESCE(SUM(c.deletions), 0)" +
            " FROM generate_series(DATE_TRUNC('day', CURRENT_DATE) - INTERVAL '31 days' + (?2 * INTERVAL '31 days')," +
            " DATE_TRUNC('day', CURRENT_DATE) + (?2 * INTERVAL '31 days'), INTERVAL '1 day')" +
            " as days(day) LEFT JOIN commits c ON DATE_TRUNC('day', c.committed_at) = days.day AND user_id = ?1 AND (?3 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY days.day ORDER BY days.day")
    List<CodePerDayObj> findAdditionsAndDeletionsAwardedByUserGroupByDay(Long user_id, Integer offset, Boolean onlyScoring);

    @NativeQuery("SELECT (weeks.week)::DATE, COALESCE(SUM(c.additions), 0), COALESCE(SUM(c.deletions), 0)" +
            " FROM generate_series(DATE_TRUNC('week', CURRENT_DATE) - INTERVAL '15 weeks' + (?2 * INTERVAL '16 weeks')," +
            " DATE_TRUNC('week', CURRENT_DATE) + (INTERVAL '1 week' - INTERVAL '1 day') + (?2 * INTERVAL '16 weeks'), INTERVAL '1 week')" +
            " as weeks(week) LEFT JOIN commits c ON DATE_TRUNC('week', c.committed_at) = weeks.week AND user_id = ?1 AND (?3 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY weeks.week ORDER BY weeks.week")
    List<CodePerDayObj> findAdditionsAndDeletionsAwardedByUserGroupByWeek(Long user_id, Integer offset, Boolean onlyScoring);

    @NativeQuery("SELECT (months.month)::DATE, COALESCE(SUM(c.additions), 0), COALESCE(SUM(c.deletions), 0)" +
            " FROM generate_series(DATE_TRUNC('month', CURRENT_DATE) - INTERVAL '11 months' + (?2 * INTERVAL '12 months')," +
            " DATE_TRUNC('month', CURRENT_DATE) + (INTERVAL '1 month' - INTERVAL '1 day') + (?2 * INTERVAL '12 months'), INTERVAL '1 month')" +
            " as months(month) LEFT JOIN commits c ON DATE_TRUNC('month', c.committed_at) = months.month AND user_id = ?1 AND (?3 = FALSE OR c.is_scoring = TRUE)" +
            " GROUP BY months.month ORDER BY months.month")
    List<CodePerDayObj> findAdditionsAndDeletionsAwardedByUserGroupByMonth(Long user_id, Integer offset, Boolean onlyScoring);
}
