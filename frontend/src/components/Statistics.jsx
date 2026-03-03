import "../styles/UserProfile.css";
import {useEffect, useState} from "react";
import {getCodePerDay, getCommitsPerDay, getCommitsPerRepo, getPointsPerDay} from "../api/api";
import CommitsPerDayChart from "./CommitsPerDayChart";
import CommitsPerRepoChart from "./CommitsPerRepoChart";
import PointsPerDayChart from "./PointsPerDayChart";
import CodePerDayChart from "./CodePerDayChart";

// ReChart graphs should use inline styling to prevent issues rendering (DOM?)
export default function Statistics({user, commitsPerDay, commitsPerRepo, pointsPerDay, codePerDay}) {
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        setLoading(false);
    }, []);

    if (loading) {
        return <p>Loading</p>
    }

    return (
        <div>
            <div style={{width: '100%', height: 250, display: 'flex'}}>
                <CommitsPerDayChart commitsPerDay={commitsPerDay}/>
                <CommitsPerRepoChart commitsPerRepo={commitsPerRepo}/>
            </div>
            <div style={{width: '100%', height: 250, display: 'flex'}}>
                <PointsPerDayChart pointsPerDay={pointsPerDay}/>
                <CodePerDayChart codePerDay={codePerDay}/>
            </div>
        </div>
    )
}