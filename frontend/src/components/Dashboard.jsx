import {useEffect, useState} from "react";
import {useNavigate} from "react-router-dom";
import {
    getCodePerDay,
    getCommitsPerDay,
    getCommitsPerRepo,
    getCommitsPerRepoSummed,
    getCurrentUser,
    getPointsPerDay
} from "../api/api";
import UserProfile from "./UserProfile";
import GameProfile from "./GameProfile";
import Statistics from "./Statistics";
import Options from "./Options";
import "../styles/Dashboard.css";

export default function Dashboard() {
    const navigate = useNavigate();
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);

    const [commitsPerDay, setCommitsPerDay] = useState([]);
    const [commitsPerRepo, setCommitsPerRepo] = useState([]);
    const [commitsPerRepoSummed, setCommitsPerRepoSummed] = useState([]);
    const [pointsPerDay, setPointsPerDay] = useState([]);
    const [codePerDay, setCodePerDay] = useState([]);

    const getStatistics = (statsTimeframe, statsOffset) => {
        getCommitsPerDay(statsTimeframe, statsOffset).then(commitsPerDay => {
            setCommitsPerDay(commitsPerDay);
            //console.log(commitsPerDay)
        })
        getCommitsPerRepo(statsTimeframe, statsOffset).then(commitsPerRepo => {
            setCommitsPerRepo(commitsPerRepo);
            //console.log(commitsPerRepo)
        })
        getCommitsPerRepoSummed(statsTimeframe, statsOffset).then(commitsPerRepoSummed => {
            setCommitsPerRepoSummed(commitsPerRepoSummed)
            console.log(commitsPerRepoSummed)
        })
        getPointsPerDay(statsTimeframe, statsOffset).then(pointsPerDay => {
            setPointsPerDay(pointsPerDay);
            //console.log(pointsPerDay)
        })
        getCodePerDay(statsTimeframe, statsOffset).then(codePerDay => {
            setCodePerDay(codePerDay);
            //console.log(codePerDay)
        })
    }

    useEffect(() => {
        getCurrentUser().then(user => {
            if (!user) {
                navigate("/");
                // todo add error message, need to login etc
            } else {
                setUser(user);
                getStatistics("daily", 0);
                setLoading(false);
            }
        })
    }, []);

    if (loading) {
        return <p>Loading</p>
    }

    return (
        <div id="dashboardContainer">
            <div id="gameProfile">
                <GameProfile user={user}/>
            </div>
            <div id="userProfile">
                <UserProfile user={user}/>
            </div>
            <div id="options">
                <Options user={user} getStatistics={getStatistics}/>
            </div>
            <div id="statistics">
                <Statistics user={user} commitsPerDay={commitsPerDay} commitsPerRepo={commitsPerRepo} commitsPerRepoSummed={commitsPerRepoSummed}
                            pointsPerDay={pointsPerDay} codePerDay={codePerDay}/>
            </div>
        </div>
    )
}