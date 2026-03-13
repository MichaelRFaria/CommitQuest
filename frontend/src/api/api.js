export async function getCurrentUser() {
    return await fetchUrl("/api/users/me");
}

export async function getCommitsPerDay(statsTimeframe, statsOffset) {
    return await fetchUrl(`/api/analytics/commits-per-day?timeframe=${statsTimeframe}&offset=${statsOffset}`);
}

export async function getCommitsPerRepo(statsTimeframe, statsOffset) {
    return await fetchUrl(`/api/analytics/commits-per-repo?timeframe=${statsTimeframe}`);
}

export async function getCommitsPerRepoSummed(statsTimeframe, statsOffset) {
    return await fetchUrl(`/api/analytics/commits-per-repo-summed?timeframe=${statsTimeframe}&offset=${statsOffset}`);
}

export async function getPointsPerDay(statsTimeframe, statsOffset) {
    return await fetchUrl(`/api/analytics/points-per-day?timeframe=${statsTimeframe}&offset=${statsOffset}`);
}

export async function getCodePerDay(statsTimeframe, statsOffset) {
    return await fetchUrl(`/api/analytics/code-per-day?timeframe=${statsTimeframe}&offset=${statsOffset}`);
}

export async function getLastCommitDate() {
    return await fetchUrl(`/api/analytics/last-commit-date`);
}

export async function syncGithubData() {
    return await fetchUrl("/api/sync/sync-github-data")
}

export async function getScopes() {
    return await fetchUrl("/api/scopes/get-scope")
}

export async function resetAccount() {
    return await fetchUrl("/api/users/reset/me")
}

async function fetchUrl(url) {
    try {
        const response = await fetch(url, {credentials: "include"});
        if (!response.ok) {
            throw new Error(`Response status: ${response.status}`);
        }

        return await response.json();
    } catch (error) {
        console.error(error.message);
    }
}