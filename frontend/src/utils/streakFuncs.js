import {convertDateToReadable} from "./utilFuncs";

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
    const rearrangedDate = `${y}-${m}-${d}`;
    return convertDateToReadable(rearrangedDate);
}