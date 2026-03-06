import "../../styles/UserProfile.css";
import {useEffect, useState} from "react";
import {getCodePerDay, getCommitsPerDay, getCommitsPerRepo, getPointsPerDay} from "../../api/api";
import CommitsPerDayChart from "../charts/CommitsPerDayChart";
import CommitsPerRepoChart from "../charts/CommitsPerRepoChart";
import PointsPerDayChart from "../charts/PointsPerDayChart";
import CodePerDayChart from "../charts/CodePerDayChart";
import CommitsPerRepoChartSummed from "../charts/CommitsPerRepoChartSummed";
import {convertDateToReadable} from "../../utils/utilFuncs";

// ReChart graphs should use inline styling to prevent issues rendering (DOM?)
export default function Statistics({
                                       user,
                                       timeframeStart,
                                       timeframeEnd,
                                       commitsPerDay,
                                       commitsPerRepo,
                                       commitsPerRepoSummed,
                                       pointsPerDay,
                                       codePerDay
                                   }) {
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        setLoading(false);
    }, []);

    if (loading) {
        return <p>Loading</p>
    }

    return (
        <div>
            <h3>Displaying statistics between {convertDateToReadable(timeframeStart)} and {convertDateToReadable(timeframeEnd)}</h3>
            <div style={{width: '100%', height: 250, display: 'flex'}}>
                <div style={{width: '100%'}}>
                    <CommitsPerDayChart commitsPerDay={commitsPerDay}/>
                </div>
                <div style={{width: '100%', display: 'flex'}}>
                    <CommitsPerRepoChart commitsPerRepo={commitsPerRepo}/>
                    <CommitsPerRepoChartSummed commitsPerRepoSummed={commitsPerRepoSummed}/>
                </div>
            </div>
            <div style={{width: '100%', height: 250, display: 'flex'}}>
                <PointsPerDayChart pointsPerDay={pointsPerDay}/>
                <CodePerDayChart codePerDay={codePerDay}/>
            </div>
        </div>
    )
}