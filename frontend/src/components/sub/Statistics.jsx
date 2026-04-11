import "../../styles/Statistics.css";
import {useEffect, useState} from "react";
import {convertDateToReadable} from "../../utils/utilFuncs";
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

    if (loading) {
        return <p>Loading</p>
    }

    return (
        <div>
            <h3>Displaying statistics
                between {convertDateToReadable(timeframeStart)} and {convertDateToReadable(timeframeEnd)}</h3>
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