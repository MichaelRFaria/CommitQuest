import "../../styles/Statistics.css";
import {useEffect, useState} from "react";
import {
    convertDateToReadable,
    getDateOfStartOfNextMonth,
    getDateOfStartOfNextWeek,
    getFirstDayOfNextWeek
} from "../../utils/utilFuncs";
import CommitsPerDayChart from "../charts/CommitsPerDayChart";
import CommitsPerRepoChartTruncated from "../charts/CommitsPerRepoChartTruncated";
import PointsPerDayChart from "../charts/PointsPerDayChart";
import CodePerDayChart from "../charts/CodePerDayChart";
import CommitsPerRepoChartSummed from "../charts/CommitsPerRepoChartSummed";

// ReChart graphs should use inline styling to prevent issues rendering (DOM issue)
// could technically do some external styling, but it would lead to two sources of styling (more convoluted)
export default function Statistics({ statsTimeframe,
                                       timeframeStart,
                                       timeframeEnd,
                                       commitsPerDay,
                                       commitsPerRepoTruncated,
                                       commitsPerRepoSummed,
                                       pointsPerDay,
                                       codePerDay
                                   }) {

    const [loading, setLoading] = useState(true);
    const [displayedTimeframe, setDisplayedTimeframe] = useState("day");

    useEffect(() => {
        setLoading(false);
    }, []);

    useEffect(() => {
        switch (statsTimeframe) {
            case "daily":
                setDisplayedTimeframe("day");
                break;
            case "weekly":
                setDisplayedTimeframe("week")
                break;
            case "monthly":
                setDisplayedTimeframe("month");
                break;
        }
    }, [statsTimeframe]);

    useEffect(() => {
        console.log("timeframe start: " + timeframeStart);
        console.log("timeframe end: " + timeframeEnd);
    }, [timeframeStart, timeframeEnd]);

    const commitsPerRepoTruncatedTimeframe = () => {
        switch (statsTimeframe) {
            case "daily":
                return "Today's"
            case "weekly":
                return "This week's"
            case "monthly":
                return "This month's"
        }
    }

    // function to get the correctly truncated timeframe end date
    // timeframe end is always the truncated version of the timeframe (today, start of this week, start of the month)
        // specifically for the week and month we need to get the next week/month, not this the start of this week/month
    const displayedTimeframeEnd = () => {
        switch (statsTimeframe) {
            case "daily":
                return convertDateToReadable(timeframeEnd);
            case "weekly":
                return getDateOfStartOfNextWeek(timeframeEnd);
            case "monthly":
                return getDateOfStartOfNextMonth(timeframeEnd)
        }
    }

    if (loading) {
        return <p>Loading</p>
    }

    return (
        <div>
            <h3>Displaying statistics
                between {convertDateToReadable(timeframeStart)} and {displayedTimeframeEnd()}</h3>
            <div id="statisticsContainer">
                <div>
                    <h3>Commits per {displayedTimeframe}:</h3>
                    <CommitsPerDayChart commitsPerDay={commitsPerDay}/>
                </div>
                <div>
                    <h3>{commitsPerRepoTruncatedTimeframe()} commits per repo:</h3>
                    <CommitsPerRepoChartTruncated commitsPerRepoTruncated={commitsPerRepoTruncated} commitsPerRepoTruncatedTimeframe={commitsPerRepoTruncatedTimeframe()}/>
                </div>
                <div>
                    <h3>Commits per repo summed:</h3>
                    <CommitsPerRepoChartSummed commitsPerRepoSummed={commitsPerRepoSummed}/>
                </div>
                <div>
                    <h3>Points per {displayedTimeframe}:</h3>
                    <PointsPerDayChart pointsPerDay={pointsPerDay}/>
                </div>
                <div>
                    <h3>Code per {displayedTimeframe}:</h3>
                    <CodePerDayChart codePerDay={codePerDay}/>
                </div>
            </div>
        </div>
    )
}