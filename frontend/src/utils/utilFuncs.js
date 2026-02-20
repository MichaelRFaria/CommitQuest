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