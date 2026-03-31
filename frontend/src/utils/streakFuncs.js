import {convertDateToReadable} from "./utilFuncs";

export function getStreakStartDate(currStreakDate, streakLength) {
    //console.log("last commit date " + currStreakDate);
    const [y, m, d] = currStreakDate.split('-'); // yyyy-mm-dd
    const jsDate = new Date(y, m - 1, d); // month is zero-indexed
    //console.log(jsDate)

    // the streak start date is inclusive in the streak length so we minus one when calculating the start date.
    //      e.g. if a streak started on 31/03/26 and the streak length is one, then the streak is from 31/03/26 to 31/03/26
    const decrement = Math.max(streakLength - 1, 0); // Math.max to prevent broken streaks (which are streak length 0) from giving a negative number (a date in the future)

    return new Date(jsDate.setDate(jsDate.getDate() - decrement));
}

export function getStreakStartDateReadable(currStreakDate, streakLength) {
    //console.log("last commit date " + currStreakDate);
    const date = getStreakStartDate(currStreakDate, streakLength);
    const stringDate = date.toLocaleDateString().replaceAll("/", "-");
    const [d, m, y] = stringDate.split('-'); // date is dd-mm-yyyy, we want to convert this into yyyy-mm-dd, so it is the same format as Java LocalDate type, which the DB uses
    const rearrangedDate = `${y}-${m}-${d}`;
    return convertDateToReadable(rearrangedDate);
}

export function checkIfStreakHasBroken(currStreakDate, streakLength) {
    //console.log(currStreakDate);
    const [y, m, d] = currStreakDate.split('-'); // yyyy-mm-dd
    const jsLastCommitDate = new Date(y, m - 1, d); // month is zero-indexed

    const today = new Date();
    today.setHours(0,0,0,0); // remove time of day for simplicity

    const daysSinceLastCommit = (today.getTime() - jsLastCommitDate.getTime()) / (1000*60*60*24);

    // if the user has a streak (streak greater than 0) and their last commit was NOT made either today or yesterday, then the commit streak has been broken
    return streakLength > 0 && daysSinceLastCommit > 1;
}