export async function getCurrentUser() {
    return await fetchUrl("/api/users/me");
}

export async function getCommitsPerDay() {
    return await fetchUrl("/api/analytics/commits-per-day");
}

export async function getCommitsPerRepo() {
    return await fetchUrl("/api/analytics/commits-per-repo");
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