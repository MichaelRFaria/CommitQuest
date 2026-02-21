import "../styles/GameProfile.css";

export default function GameProfile({user}) {
    return (
        <>
            <div id="gameProfileLevelContainer">
                <h1>Level<br/>your level</h1>
                <div id="levelPointsTips">
                    <p>your points this level</p>
                    <p>points to reach next level</p>
                </div>
                <progress id="levelProgressBar" value="10" max="100"></progress>
                <p>total points to date:<br/> {user.totalPoints}</p>
            </div>
        </>
    )
}