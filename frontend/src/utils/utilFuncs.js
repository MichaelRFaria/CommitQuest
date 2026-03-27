//
// DATE CONVERSION FUNCTIONS
//

// simple helper function to convert a string from the yyyy-mm-dd date format to a human-readable format
// 2025-01-23 -> "23 January 2025"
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

export function convertDateToReadable(date) {
    let [y, m, d] = date.split('-');

    if (d !== undefined && d.startsWith('0')) { // stripping preceding 0 from day. e.g "09 March 2026" should be "9 March 2026"
        d = d.charAt(1);
    }

    return `${d} ${monthNumToWord[m]}, ${y}`;
}

function getCurrentDate() {
    const date = new Date().toLocaleDateString().replaceAll("/", "-");
    //console.log(date);
    const [d, m, y] = date.split('-'); // date is dd-mm-yyyy, we want to convert this into yyyy-mm-dd, so it is the same format as Java LocalDate type, which the DB uses
    //console.log(y.concat(m,d))
    return `${y}-${m}-${d}`;
}

export function getCurrentDateReadable() {
    return convertDateToReadable(getCurrentDate());
}

export function getStreakStartDate(currStreakDate, streakLength) {
    const [y, m, d] = currStreakDate.split('-'); // yyyy-mm-dd
    const jsDate = new Date(y, m - 1, d); // month is zero-indexed
    //console.log(jsDate)
    //console.log(new Date(jsDate.setDate(jsDate.getDate() - (streakLength - 1))))
    return new Date(jsDate.setDate(jsDate.getDate() - (streakLength - 1)));
}

export function getStreakStartDateReadable(currStreakDate, streakLength) {
    const date = getStreakStartDate(currStreakDate, streakLength);
    const stringDate = date.toLocaleDateString().replaceAll("/", "-");
    const [d, m, y] = stringDate.split('-'); // date is dd-mm-yyyy, we want to convert this into yyyy-mm-dd, so it is the same format as Java LocalDate type, which the DB uses
    const rearragnedDate =  `${y}-${m}-${d}`;
    return convertDateToReadable(rearragnedDate);
}

export function convertChartDate(date, scale) {
    let [y, m, d] = date.split('-'); // yyyy-mm-dd

    switch (scale) {
        case "daily": case "weekly": // todo weekly should have some sort of unique format but everything seems to long
            if (d !== undefined && d.startsWith('0')) { // stripping preceding 0 from day. e.g "09 March 2026" should be "9 March 2026"
                d = d.charAt(1);
            }
            m = monthNumToWord[m].substring(0,3);
            return `${d} ${m}`;
        case "monthly":
            return monthNumToWord[m].substring(0,3);
    }
}

//
// PLAYER POINTS/LEVEL FUNCTIONS
//

// level = ceil(sqrt(totalPoints / k)) where k is tuning constant

// function to calculate the player's level given their total points
export function calculatePlayerLevel(points) {
    const tuningConstant = 100;

    return Math.max(1, Math.ceil(Math.sqrt(points/tuningConstant))); // max needed as with zero points, you would be level 0 (also leads to calculatePlayerPointsThisLevel giving a negative integer)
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

// function to calculate the users percentile ranking on the leaderboard
export function calculateLeaderboardPercentile(ranking, numOfUsers) {
    return ((ranking / numOfUsers) * 100).toFixed(1);
}