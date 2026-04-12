import "../../styles/Statistics.css";
import {useEffect, useState} from "react";
import {
    convertDateToReadable,
    getDateOfStartOfNextMonth,
    getDateOfStartOfNextWeek
} from "../../utils/utilFuncs";
import CommitsPerDayChart from "../charts/CommitsPerDayChart";
import CommitsPerRepoChartTruncated from "../charts/CommitsPerRepoChartTruncated";
import PointsPerDayChart from "../charts/PointsPerDayChart";
import CodePerDayChart from "../charts/CodePerDayChart";
import CommitsPerRepoChartSummed from "../charts/CommitsPerRepoChartSummed";

// component that shows the user's statistics in the form of various graphs
export default function Statistics({ statsTimeframe,
                                       timeframeStart,
                                       timeframeEnd,
                                       commitsPerDay,
                                       commitsPerRepoTruncated,
                                       commitsPerRepoSummed,
                                       pointsPerDay,
                                       codePerDay
                                   }) {

    const [displayedTimeframe, setDisplayedTimeframe] = useState("day");

    // if the statistics timeframe changes, we change the displayed timeframe,
    // which is used to calculate the end date of the statistics timeframe range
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

    // calculating correct phrase to use for the commits per repo (today/this week/this month) pie chart title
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
    // timeframeEnd is always the truncated version of the timeframe (today, start of this week, start of the month)
        // specifically for the week and month we need to get the next week/month, not this the start of this week/month as this week/month are included in the displayed data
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