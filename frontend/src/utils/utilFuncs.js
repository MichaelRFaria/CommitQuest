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

export function convertChartDate(date, scale) {
    let [y, m, d] = date.split('-'); // yyyy-mm-dd

    switch (scale) {
        case "daily":
        case "weekly": // todo weekly should have some sort of unique format but everything seems to long
            if (d !== undefined && d.startsWith('0')) { // stripping preceding 0 from day. e.g "09 March 2026" should be "9 March 2026"
                d = d.charAt(1);
            }
            m = monthNumToWord[m].substring(0, 3);
            return `${d} ${m}`;
        case "monthly":
            return monthNumToWord[m].substring(0, 3);
    }
}

// helper function to format a number with commas, increasing readability of large numbers
// e.g. 1000000 -> 1,000,000
export function formatNumber(num) {
    return new Intl.NumberFormat('en-GB').format(num);
}