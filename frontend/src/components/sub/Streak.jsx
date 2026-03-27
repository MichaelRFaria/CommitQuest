import "../../styles/Streak.css"
import {
    convertDateToReadable,
} from "../../utils/utilFuncs";
import {getStreakStartDateReadable} from "../../utils/streakFuncs";

export default function Streak({user, lastCommitDate}) {
    return (
        <>
            <div id="userStreaksContainer">
                <h3>Your Streak:</h3>
                <div>
                    <div>
                        <p className="streakUnderline">Last Commit:</p>
                        <p>{convertDateToReadable(lastCommitDate)}</p>
                    </div>
                    <div>
                        <p className="streakUnderline">Current Streak:</p>
                        <p>{getStreakStartDateReadable(lastCommitDate, user.streak.currentStreak)} to {convertDateToReadable(lastCommitDate)}</p>
                        <p>({user.streak.currentStreak} {(user.streak.currentStreak === 1) ? "day" : "days"})</p>

                    </div>
                    <div>
                        <p className="streakUnderline">Best Streak:</p>
                        <p>{user.streak.longestStreak}</p>
                    </div>
                </div>
            </div>
        </>
    )
}