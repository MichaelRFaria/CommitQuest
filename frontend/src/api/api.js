// function to get the logged-in user from the backend
export async function getCurrentUser() {
    return await fetchUrl("/api/users/me");
}

// function to get a specific user from the backend
export async function getUser(accountId) {
    return await fetchUrl(`/api/users/${accountId}`);
}

// function to get the stats about number of commits in a given timeframe
export async function getCommitsPerDay(statsTimeframe, statsOffset, onlyScoring) {
    return await fetchUrl(`/api/analytics/commits-per-day?timeframe=${statsTimeframe}&offset=${statsOffset}&only_scoring=${onlyScoring}`);
}

// function to get the stats about number of commits in a given timeframe (today, this week, this month)
export async function getCommitsPerRepoTruncated(statsTimeframe, onlyScoring) {
    return await fetchUrl(`/api/analytics/commits-per-repo-truncated?timeframe=${statsTimeframe}&only_scoring=${onlyScoring}`);
}

// function to get the stats about number of commits per repo in a given timeframe
export async function getCommitsPerRepoSummed(statsTimeframe, statsOffset, onlyScoring) {
    return await fetchUrl(`/api/analytics/commits-per-repo-summed?timeframe=${statsTimeframe}&offset=${statsOffset}&only_scoring=${onlyScoring}`);
}

// function to get the stats about total points accumulated in a given timeframe
export async function getPointsPerDay(statsTimeframe, statsOffset, onlyScoring) {
    return await fetchUrl(`/api/analytics/points-per-day?timeframe=${statsTimeframe}&offset=${statsOffset}&only_scoring=${onlyScoring}`);
}

// function to get the stats about number of code changes in a given timeframe
export async function getCodePerDay(statsTimeframe, statsOffset, onlyScoring) {
    return await fetchUrl(`/api/analytics/code-per-day?timeframe=${statsTimeframe}&offset=${statsOffset}&only_scoring=${onlyScoring}`);
}

// function to get a specific user's ranking on the leaderboard
export async function getUserRanking(accountId) {
    return await fetchUrl(`/api/analytics/user-ranking/${accountId}`);
}

// function to get the total number of users registered to CommitQuest
export async function getTotalNumberOfUsers() {
    return await fetchUrl(`/api/users/number-of-users`);
}

// function to fetch the leaderboard
export async function getLeaderboardData(leaderboardOffset) {
    return await fetchUrl(`/api/analytics/leaderboard-data?offset=${leaderboardOffset}`);
}

// function to get the stats about the logged-in user's commits that they've made today
export async function getCommitLogData() {
    return await fetchUrl(`/api/analytics/commit-log-data`);
}

// function to get the total number of commits made by a user
export async function getCommitCountFromUser(githubId) {
    return await fetchUrl(`/api/analytics/number-of-commits?githubId=${githubId}`);
}

// function to get the total number of code changes made by a user
export async function getCodeChangeCountFromUser(githubId) {
    return await fetchUrl(`/api/analytics/number-of-code-changes?githubId=${githubId}`);
}

// function to start synchronising the logged-in user's GitHub data with CommitQuest's database
export async function syncGithubData() {
    return await fetchUrl("/api/sync/sync-github-data", "PUT")
}

// function to check if the logged-in user's GitHub data is currently being synchronised
export async function checkSyncStatus() {
    return await fetchUrl("/api/sync/sync-status")
}

// function to check the OAuth app scopes (permissions) that the logged-in user has granted
export async function getScopes() {
    return await fetchUrl("/api/scopes/get-scope")
}

// function to start resetting the logged-in user's account
export async function resetAccount() {
    return await fetchUrl("/api/users/reset/me", "PUT")
}

// function to start deleting the logged-in user's account
export async function deleteAccount() {
    return await fetchUrl("/api/users/delete/me", "DELETE")
}

// function to start resetting the logged-in user's commit streak
export async function resetStreak() {
    return await fetchUrl("/api/streaks/reset/me", "PUT")
}

// helper function to make HTTP calls
async function fetchUrl(url, method = "GET") {
    try {
        const response = await fetch(url, {method: method, credentials: "include"});
        if (!response.ok) {
            console.error(`Response status: ${response.status}`);
            return null;
        }

        return await response.json();
    } catch (error) {
        console.error(error.message);
    }
}