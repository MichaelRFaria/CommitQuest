import "../../styles/Streak.css"
import {
    convertDateToReadable,
    getCurrentDateReadable,
    getStreakStartDateReadable
} from "../../utils/utilFuncs";

export default function Streak({user, lastCommitDate}) {
    return (
        <>
            <div id="userStreaksContainer">
                <h3>Your Streak:</h3>
                <div>
                    <p>Date Today:<br/>
                        {getCurrentDateReadable()}</p>
                    <p>Last Commit:<br/>
                        {convertDateToReadable(lastCommitDate)}</p>
                    <p>Current
                        Streak:<br/>{getStreakStartDateReadable(lastCommitDate, user.streak.currentStreak)} to {convertDateToReadable(lastCommitDate)}<br/>
                        ({user.streak.currentStreak} {(user.streak.currentStreak === 1) ? "day" : "days"})
                    </p>
                    <p>Best Streak:<br/>
                        {user.streak.longestStreak}</p>
                </div>
            </div>
        </>
    )
}