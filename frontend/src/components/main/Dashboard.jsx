import {useCallback, useEffect, useState} from "react";
import {useNavigate} from "react-router-dom";
import {
    getCodePerDay,
    getCommitsPerDay,
    getCommitsPerRepoTruncated,
    getCommitsPerRepoSummed,
    getCurrentUser,
    getPointsPerDay
} from "../../api/api";
import UserProfile from "../sub/UserProfile";
import GameProfile from "../sub/GameProfile";
import Statistics from "../sub/Statistics";
import Options from "../sub/Options";
import Streak from "../sub/Streak";
import "../../styles/Dashboard.css";
import {convertChartDate} from "../../utils/utilFuncs";

export default function Dashboard() {
    const navigate = useNavigate();
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);

    const [commitsPerDay, setCommitsPerDay] = useState([]);
    const [commitsPerRepoTruncated, setCommitsPerRepoTruncated] = useState([]);
    const [commitsPerRepoSummed, setCommitsPerRepoSummed] = useState([]);
    const [pointsPerDay, setPointsPerDay] = useState([]);
    const [codePerDay, setCodePerDay] = useState([]);

    const [statsTimeframe, setStatsTimeframe] = useState("daily");
    const [timeframeStart, setTimeframeStart] = useState("");
    const [timeframeEnd, setTimeframeEnd] = useState("");

    const getStatistics = useCallback((statsTimeframe, statsOffset, onlyScoring) => {
        getCommitsPerDay(statsTimeframe, statsOffset, onlyScoring).then(commitsPerDay => {
            setCommitsPerDay(commitsPerDay.map(item => ({
                ...item, date: convertChartDate(item.date, statsTimeframe)
            })))

            // we do this here as opposed to in Statistics.jsx, to ensure that commitsPerDay is not empty
            // commitsPerDay is ordered so index 0, is the earliest date, and index length-1 is the latest date
            setTimeframeStart(commitsPerDay[0].date);
            setTimeframeEnd(commitsPerDay[commitsPerDay.length - 1].date);
            //console.log(commitsPerDay)
        })
        getCommitsPerRepoTruncated(statsTimeframe, onlyScoring).then(commitsPerRepoTruncated => {
            setCommitsPerRepoTruncated(commitsPerRepoTruncated);
            //console.log(commitsPerRepoTruncated)
        })
        getCommitsPerRepoSummed(statsTimeframe, statsOffset, onlyScoring).then(commitsPerRepoSummed => {
            setCommitsPerRepoSummed(commitsPerRepoSummed)
            console.log(commitsPerRepoSummed)
        })
        getPointsPerDay(statsTimeframe, statsOffset, onlyScoring).then(pointsPerDay => {
            setPointsPerDay(pointsPerDay.map(item => ({
                ...item, date: convertChartDate(item.date, statsTimeframe)
            })))
            //console.log(pointsPerDay)
        })
        getCodePerDay(statsTimeframe, statsOffset, onlyScoring).then(codePerDay => {
            setCodePerDay(codePerDay.map(item => ({
                ...item, date: convertChartDate(item.date, statsTimeframe)
            })))
            //console.log(codePerDay)
        })
        getCurrentUser().then(user => {
            setUser(user)
        })
    }, [])

    useEffect(() => {
        getCurrentUser().then(user => {
            if (!user) {
                navigate("/");
                // todo add error message, need to login etc
            } else {
                setUser(user);
                setLoading(false);
            }
        })
    }, []);

    if (loading) {
        return <p>Loading</p>
    }

    return (
        <div id="dashboardContainer">
            <div id="userStreak">
                <Streak user={user}/>
            </div>
            <div id="gameProfile">
                <GameProfile user={user}/>
            </div>
            <div id="userProfile">
                <UserProfile user={user}/>
            </div>
            <div id="options">
                <Options statsTimeframe={statsTimeframe} setStatsTimeframe={setStatsTimeframe} getStatistics={getStatistics}/>
            </div>
            <div id="statistics">
                <Statistics statsTimeframe={statsTimeframe} timeframeStart={timeframeStart} timeframeEnd={timeframeEnd}
                            commitsPerDay={commitsPerDay} commitsPerRepoTruncated={commitsPerRepoTruncated}
                            commitsPerRepoSummed={commitsPerRepoSummed}
                            pointsPerDay={pointsPerDay} codePerDay={codePerDay}/>
            </div>
        </div>
    )
}