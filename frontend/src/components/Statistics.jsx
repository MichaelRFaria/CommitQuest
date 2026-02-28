import "../styles/UserProfile.css";
import {useEffect, useState} from "react";
import {getCodePerDay, getCommitsPerDay, getCommitsPerRepo, getPointsPerDay} from "../api/api";
import CommitsPerDayChart from "./CommitsPerDayChart";
import CommitsPerRepoChart from "./CommitsPerRepoChart";
import PointsPerDayChart from "./PointsPerDayChart";
import CodePerDayChart from "./CodePerDayChart";

// ReChart graphs should use inline styling to prevent issues rendering (DOM?)
export default function Statistics({user}) {
    const [commitsPerDay, setCommitsPerDay] = useState([]);
    const [commitsPerRepo, setCommitsPerRepo] = useState([]);
    const [pointsPerDay, setPointsPerDay] = useState([]);
    const [codePerDay, setCodePerDay] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        getCommitsPerDay().then(commitsPerDay => {
            setCommitsPerDay(commitsPerDay);
            //console.log(commitsPerDay)
        })
        getCommitsPerRepo().then(commitsPerRepo => {
            setCommitsPerRepo(commitsPerRepo);
            //console.log(commitsPerRepo)
        })
        getPointsPerDay().then(pointsPerDay => {
            setPointsPerDay(pointsPerDay);
            //console.log(pointsPerDay)
        })
        getCodePerDay().then(codePerDay => {
            setCodePerDay(codePerDay);
            console.log(codePerDay)
        })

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