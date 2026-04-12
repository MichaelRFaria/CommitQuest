import {convertDateToReadable} from "./utilFuncs";

// function to get the starting date of a streak given the end of the streak and the overall streak length
export function getStreakStartDate(currStreakDate, streakLength) {
    //console.log("last commit date " + currStreakDate);

    // extract year, month and day from String/LocalDate date and construct a Date object using those values
    const [y, m, d] = currStreakDate.split('-'); // yyyy-mm-dd
    const jsDate = new Date(y, m - 1, d); // month is zero-indexed
    //console.log(jsDate)

    // the streak start date is inclusive in the streak length so we minus one when calculating the start date.
    //      e.g. if a streak started on 31/03/26 and the streak length is one, then the streak is from 31/03/26 to 31/03/26
    const decrement = Math.max(streakLength - 1, 0); // Math.max to prevent broken streaks (which are streak length 0) from giving a negative number (a date in the future)

    return new Date(jsDate.setDate(jsDate.getDate() - decrement));
}

// function to get the starting date of a streak given the end of the streak and the overall streak length (in a more readable format)
export function getStreakStartDateReadable(currStreakDate, streakLength) {
    //console.log("last commit date " + currStreakDate);

    // extract year, month and day from String/LocalDate date and construct a Date object using those values
    const date = getStreakStartDate(currStreakDate, streakLength);
    const stringDate = date.toLocaleDateString().replaceAll("/", "-");
    const [d, m, y] = stringDate.split('-'); // date is dd-mm-yyyy, we want to convert this into yyyy-mm-dd, so it is the same format as Java LocalDate type, which the DB uses
    const rearrangedDate = `${y}-${m}-${d}`;
    return convertDateToReadable(rearrangedDate);
}

// function to check if the a streak has broken given the streak date and length
export function checkIfStreakHasBroken(currStreakDate, streakLength) {
    //console.log(currStreakDate);

    // extract year, month and day from String/LocalDate date and construct a Date object using those values
    const [y, m, d] = currStreakDate.split('-'); // yyyy-mm-dd
    const jsLastCommitDate = new Date(y, m - 1, d); // month is zero-indexed

    // get the date today
    const today = new Date();
    today.setHours(0,0,0,0); // remove time of day for simplicity

    // get the days since last commit
    const daysSinceLastCommit = (today.getTime() - jsLastCommitDate.getTime()) / (1000*60*60*24);

    // if the user has a streak (streak greater than 0) and their last commit was NOT made either today or yesterday, then the commit streak has been broken
    return streakLength > 0 && daysSinceLastCommit > 1;
}