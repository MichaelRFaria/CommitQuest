// level = ceil(sqrt(totalPoints / k)) where k is tuning constant

// function to calculate the player's level given their total account points
export function calculatePlayerLevel(points) {
    const tuningConstant = 150;

    return Math.max(1, Math.ceil(Math.sqrt(points / tuningConstant))); // Math.max needed as with zero points, you would be level 0 (also leads to calculatePlayerPointsThisLevel giving a negative integer)
}

// function to calculate how many points are needed for a given level
function calculatePointsNeededForLevel(currentLevel) {
    const tuningConstant = 150;

    return Math.pow((currentLevel), 2) * tuningConstant
}

// function to calculate how many points the user has gained during this level
export function calculatePlayerPointsThisLevel(points) {
    const playerLevel = calculatePlayerLevel(points);
    const pointsNeededForCurrentLevel = calculatePointsNeededForLevel(playerLevel - 1); // counteract Math.ceil in calculatePlayerLevel

    return points - pointsNeededForCurrentLevel;
}

// function to calculate the amount of points needed to level up
export function calculatePlayerPointsToLevelUp(points) {
    const playerLevel = calculatePlayerLevel(points);

    return calculatePointsNeededForLevel(playerLevel + 1) - calculatePointsNeededForLevel(playerLevel);
}

// function to calculate the percentage value that the progress bar should be filled
export function calculateProgressBarPercentage(points) {
    const pointsThisLevel = calculatePlayerPointsThisLevel(points);
    const pointsToLevelUp = calculatePlayerPointsToLevelUp(points);

    return (pointsThisLevel / pointsToLevelUp) * 100;
}

// function to calculate the user's ranking percentile on the leaderboard
export function calculateLeaderboardPercentile(ranking, numOfUsers) {
    return ((ranking / numOfUsers) * 100).toFixed(1);
}