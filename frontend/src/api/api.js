export async function getCurrentUser() {
    return await fetchUrl("/api/users/me");
}

export async function getCommitsPerDay(statsTimeframe) {
    return await fetchUrl(`/api/analytics/commits-per-day?timeframe=${statsTimeframe}`);
}

export async function getCommitsPerRepo(statsTimeframe) {
    return await fetchUrl(`/api/analytics/commits-per-repo?timeframe=${statsTimeframe}`);
}

export async function getPointsPerDay(statsTimeframe) {
    return await fetchUrl(`/api/analytics/points-per-day?timeframe=${statsTimeframe}`);
}

export async function getCodePerDay(statsTimeframe) {
    return await fetchUrl(`/api/analytics/code-per-day?timeframe=${statsTimeframe}`);
}

export async function syncGithubData() {
    return await fetchUrl("/api/sync/sync-github-data")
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