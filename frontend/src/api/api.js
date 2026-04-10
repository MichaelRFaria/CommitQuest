export async function getCurrentUser() {
    return await fetchUrl("/api/users/me");
}

export async function getUser(accountId) {
    return await fetchUrl(`/api/users/${accountId}`);
}

export async function getCommitsPerDay(statsTimeframe, statsOffset, onlyScoring) {
    return await fetchUrl(`/api/analytics/commits-per-day?timeframe=${statsTimeframe}&offset=${statsOffset}&only_scoring=${onlyScoring}`);
}

export async function getCommitsPerRepoTruncated(statsTimeframe, onlyScoring) {
    return await fetchUrl(`/api/analytics/commits-per-repo-truncated?timeframe=${statsTimeframe}&only_scoring=${onlyScoring}`);
}

export async function getCommitsPerRepoSummed(statsTimeframe, statsOffset, onlyScoring) {
    return await fetchUrl(`/api/analytics/commits-per-repo-summed?timeframe=${statsTimeframe}&offset=${statsOffset}&only_scoring=${onlyScoring}`);
}

export async function getPointsPerDay(statsTimeframe, statsOffset, onlyScoring) {
    return await fetchUrl(`/api/analytics/points-per-day?timeframe=${statsTimeframe}&offset=${statsOffset}&only_scoring=${onlyScoring}`);
}

export async function getCodePerDay(statsTimeframe, statsOffset, onlyScoring) {
    return await fetchUrl(`/api/analytics/code-per-day?timeframe=${statsTimeframe}&offset=${statsOffset}&only_scoring=${onlyScoring}`);
}

export async function getUserRanking(accountId) {
    return await fetchUrl(`/api/analytics/user-ranking/${accountId}`);
}

export async function getTotalNumberOfUsers() {
    return await fetchUrl(`/api/users/number-of-users`);
}

export async function getLeaderboardData(leaderboardOffset) {
    return await fetchUrl(`/api/analytics/leaderboard-data?offset=${leaderboardOffset}`);
}

export async function getCommitLogData() {
    return await fetchUrl(`/api/analytics/commit-log-data`);
}

export async function getCommitCountFromUser(githubId) {
    return await fetchUrl(`/api/analytics/number-of-commits?githubId=${githubId}`);
}

export async function getCodeChangeCountFromUser(githubId) {
    return await fetchUrl(`/api/analytics/number-of-code-changes?githubId=${githubId}`);
}

export async function syncGithubData() {
    return await fetchUrl("/api/sync/sync-github-data")
}

export async function checkSyncStatus() {
    return await fetchUrl("/api/sync/sync-status")
}

export async function getScopes() {
    return await fetchUrl("/api/scopes/get-scope")
}

export async function resetAccount() {
    return await fetchUrl("/api/users/reset/me")
}

export async function deleteAccount() {
    return await fetchUrl("/api/users/delete/me")
}

export async function resetStreak() {
    return await fetchUrl("/api/streaks/reset/me")
}

async function fetchUrl(url) {
    try {
        const response = await fetch(url, {credentials: "include"});
        if (!response.ok) {
            console.error(`Response status: ${response.status}`);
            return null;
        }

        return await response.json();
    } catch (error) {
        console.error(error.message);
    }
}