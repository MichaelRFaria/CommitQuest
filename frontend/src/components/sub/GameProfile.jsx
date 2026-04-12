import "../../styles/GameProfile.css";
import {
    calculateLeaderboardPercentile,
    calculatePlayerLevel,
    calculatePlayerPointsThisLevel,
    calculatePlayerPointsToLevelUp,
    calculateProgressBarPercentage
} from "../../utils/gameProfileFuncs";
import {useEffect, useState} from "react";
import {getTotalNumberOfUsers, getUserRanking} from "../../api/api";
import {useNavigate} from "react-router-dom";
import {formatNumber} from "../../utils/utilFuncs";

// component that displays the user's "game profile"
export default function GameProfile({user}) {
    const navigate = useNavigate();
    const [userRanking, setUserRanking] = useState(1);
    const [numberOfUsers, setNumberOfUsers] = useState(1);

    // on component mount, get user's ranking on the leaderboard and total number of users (to calculate leaderboard percentile)
    useEffect(() => {
        getUserRanking(user.githubId).then(userRanking => {
            //console.log(userRanking)
            setUserRanking(userRanking)
        })

        getTotalNumberOfUsers().then(numberOfUsers => {
            //console.log(numberOfUsers)
            setNumberOfUsers(numberOfUsers)
        })
    }, []);

    return (
        <>
            <div id="gameProfileContainer">
                <div id="gameProfileLevelContainer">
                    <h2>Level</h2>
                    <h1>{formatNumber(calculatePlayerLevel(user.totalPoints))}</h1>
                </div>
                <div id="levelPointsTips">
                    <p>{formatNumber(calculatePlayerPointsThisLevel(user.totalPoints))} XP</p>
                    <p>{formatNumber(calculatePlayerPointsToLevelUp(user.totalPoints))} XP</p>
                </div>
                <progress id="levelProgressBar" value={calculateProgressBarPercentage(user.totalPoints)}
                          max="100"></progress>
                <div id="gameProfilePointsAndRank">
                    <p>Lifetime Points Accumulated:<br/> {formatNumber(user.totalPoints)}</p>
                    <p>Ranked {formatNumber(userRanking)} out
                        of {formatNumber(numberOfUsers)} (top {calculateLeaderboardPercentile(userRanking, numberOfUsers)}%)</p>
                    <p id="gameProfileLeaderboardLink" onClick={() => navigate("/leaderboard")}>View leaderboard</p>
                </div>
            </div>
        </>
    )
}