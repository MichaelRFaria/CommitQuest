// simple helper function to convert a string from the yyyy-mm-dd date format to a human-readable format
// 2025-01-23 -> "23 January 2025"
export function convertDateToReadable(date) {
    const [y, m, d] = date.split('-');
    const monthNumToWord = {
        "01": "January",
        "02": "February",
        "03": "March",
        "04": "April",
        "05": "May",
        "06": "June",
        "07": "July",
        "08": "August",
        "09": "September",
        "10": "October",
        "11": "November",
        "12": "December"
    }

    return `${d} ${monthNumToWord[m]}, ${y}`;
}

// level = ceil(sqrt(totalPoints / k)) where k is tuning constant

// function to calculate the player's level given their total points
export function calculatePlayerLevel(points) {
    const tuningConstant = 100;

    // ceiling the level (as opposed to flooring it), so that the user starts as level 1
    return Math.ceil(Math.sqrt(points/tuningConstant))
}

// function to calculate how many points are needed for a given level
function calculatePointsNeededForLevel(currentLevel) {
    const tuningConstant = 100;

    return Math.pow((currentLevel), 2) * tuningConstant
}

// function to calculate how many points the user has gained during this level
export function calculatePlayerPointsThisLevel(points) {
    const playerLevel = calculatePlayerLevel(points);
    const pointsNeededForCurrentLevel = calculatePointsNeededForLevel(playerLevel - 1); // counteract Math.ciel in calculatePlayerLevel
    console.log(playerLevel);
    console.log(pointsNeededForCurrentLevel)

    return points - pointsNeededForCurrentLevel;
}

// function to calculate the amount of points needed to level up
export function calculatePlayerPointsToLevelUp(points) {
    const playerLevel = calculatePlayerLevel(points);

    return calculatePointsNeededForLevel(playerLevel + 1);
}

// function to calculate the percentage value that the progress bar should be filled
// (technically value and max attributes can just be assigned to the players points this level and the player points to level up, but im not sure if large numbers for these attributes can break the progress bar
export function calculateProgressBarPercentage(points) {
    const pointsThisLevel = calculatePlayerPointsThisLevel(points);
    const pointsToLevelUp = calculatePlayerPointsToLevelUp(points);

    // Math.floor ??
    return (pointsThisLevel / pointsToLevelUp) * 100;
}