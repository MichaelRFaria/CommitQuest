import "../../styles/GameProfile.css";
import {
    calculatePlayerLevel,
    calculatePlayerPointsThisLevel,
    calculatePlayerPointsToLevelUp,
    calculateProgressBarPercentage
} from "../../utils/utilFuncs";
import {useEffect} from "react";

export default function GameProfile({user}) {
    useEffect(() => {
        //console.log(user);
        //console.log("user points" + user.totalPoints)
    }, []);

    return (
        <>
            <div id="gameProfileContainer">
                <div id="gameProfileLevelContainer">
                    <h2>Level</h2>
                    <h1>{calculatePlayerLevel(user.totalPoints)}</h1>
                </div>
                <div id="levelPointsTips">
                    <p>{calculatePlayerPointsThisLevel(user.totalPoints)} XP</p>
                    <p>{calculatePlayerPointsToLevelUp(user.totalPoints)} XP</p>
                </div>
                <progress id="levelProgressBar" value={calculateProgressBarPercentage(user.totalPoints)}
                          max="100"></progress>
                <p>Lifetime Points Accumulated:<br/> {user.totalPoints}</p>
            </div>
        </>
    )
}