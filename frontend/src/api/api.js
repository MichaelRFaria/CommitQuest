export async function getCurrentUser() {
    const url = "/api/users/me";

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

export async function getCommitsPerDay() {
    const url = "/api/analytics/commits-per-day";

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

export async function getCommitsPerRepo() {
    const url = "/api/analytics/commits-per-repo";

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