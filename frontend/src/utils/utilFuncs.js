// helper dictionary to convert a month given as a number to the word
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

// simple helper function to convert a string from the yyyy-mm-dd date format to a human-readable format
// 2025-01-23 -> "23 January 2025"
export function convertDateToReadable(date) {
    // extract year, month and day from String/LocalDate date
    let [y, m, d] = date.split('-');

    if (d !== undefined && d.startsWith('0')) { // stripping preceding 0 from day. e.g "09 March 2026" should be "9 March 2026"
        d = d.charAt(1);
    }

    return `${d} ${monthNumToWord[m]}, ${y}`;
}

// function to convert the date associated with an item in the array of chart data,
// to display either the day and month (e.g "28 Mar") or just the month (e.g. "Mar") based on the scale
export function convertChartDate(date, scale) {
    // extract year, month and day from String/LocalDate date
    let [y, m, d] = date.split('-'); // yyyy-mm-dd

    switch (scale) {
        case "daily":
        case "weekly":
            if (d !== undefined && d.startsWith('0')) { // stripping preceding 0 from day. e.g "09 March 2026" should be "9 March 2026"
                d = d.charAt(1);
            }
            m = monthNumToWord[m].substring(0, 3);
            return `${d} ${m}`;
        case "monthly":
            return monthNumToWord[m].substring(0, 3);
    }
}

// function to get the start of next week to correctly show the weekly timeframe end date
export function getDateOfStartOfNextWeek(date) {
    let [y, m, d] = date.split('-'); // yyyy-mm-dd
    const jsDate = new Date(y, m - 1, d); // month is zero-indexed

    jsDate.setDate(jsDate.getDate() + 7); // input date is start of the week, so we just add 7 days

    const stringDate = jsDate.toLocaleDateString().replaceAll("/", "-");
    [d, m, y] = stringDate.split('-'); // date is dd-mm-yyyy, we want to convert this into yyyy-mm-dd, so it is the same format as Java LocalDate type, which the DB uses
    const rearrangedDate = `${y}-${m}-${d}`;
    return convertDateToReadable(rearrangedDate);
}

// function to get the start of next week to correctly show the monthly timeframe end date
export function getDateOfStartOfNextMonth(date) {
    let [y, m, d] = date.split('-'); // yyyy-mm-dd
    const jsDate = new Date(y, m - 1, d); // month is zero-indexed
    //console.log(jsDate)

    jsDate.setMonth(jsDate.getMonth() + 1); // input date is start of the month, so we just add 1 month
    //console.log(jsDate)

    const stringDate = jsDate.toLocaleDateString().replaceAll("/", "-");
    [d, m, y] = stringDate.split('-'); // date is dd-mm-yyyy, we want to convert this into yyyy-mm-dd, so it is the same format as Java LocalDate type, which the DB uses
    const rearrangedDate = `${y}-${m}-${d}`;
    //console.log(rearrangedDate);
    return convertDateToReadable(rearrangedDate);
}

// helper function to format a number with commas, increasing readability of large numbers
// e.g. 1000000 -> 1,000,000
export function formatNumber(num) {
    return new Intl.NumberFormat('en-GB').format(num);
}

// helper function to give the current stats offset, given the timescale frequency and timescale offset
// give better name
export function timeFrequencyToTimeUnit(offset, scale) {
    let sign = offset >= 0 ? "+" : "";

    switch (scale) {
        case "daily":
            return sign + (offset * 31) + " days"
        case "weekly":
            return sign + (offset * 16) + " weeks"
        case "monthly":
            return sign + (offset * 12) + " months"
    }
}