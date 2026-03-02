export async function getCurrentUser() {
    return await fetchUrl("/api/users/me");
}

export async function getCommitsPerDay() {
    return await fetchUrl("/api/analytics/commits-per-day");
}

export async function getCommitsPerRepo() {
    return await fetchUrl("/api/analytics/commits-per-repo");
}

export async function getPointsPerDay() {
    return await fetchUrl("/api/analytics/points-per-day");
}

export async function getCodePerDay() {
    return await fetchUrl("/api/analytics/code-per-day");
}

export async function syncGithubData() {
    await fetchUrl("/api/async/sync-github-data")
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