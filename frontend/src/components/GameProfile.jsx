import "../styles/GameProfile.css";
import {
    calculatePlayerLevel,
    calculatePlayerPointsThisLevel,
    calculatePlayerPointsToLevelUp,
    calculateProgressBarPercentage
} from "../utils/utilFuncs";

export default function GameProfile({user}) {
    return (
        <>
            <div id="gameProfileLevelContainer">
                <h1>Level<br/>{calculatePlayerLevel(user.totalPoints)}</h1>
                <div id="levelPointsTips">
                    <p>{calculatePlayerPointsThisLevel(user.totalPoints)}</p>
                    <p>{calculatePlayerPointsToLevelUp(user.totalPoints)}</p>
                </div>
                <progress id="levelProgressBar" value={calculateProgressBarPercentage(user.totalPoints)} max="100"></progress>
                <p>Total Points Accumulated:<br/> {user.totalPoints}</p>
            </div>
        </>
    )
}