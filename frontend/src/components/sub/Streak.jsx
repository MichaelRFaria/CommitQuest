import "../../styles/Streak.css"
import {
    convertDateToReadable, formatNumber,
} from "../../utils/utilFuncs";
import {checkIfStreakHasBroken, getStreakStartDateReadable} from "../../utils/streakFuncs";
import {useEffect, useState} from "react";
import Notification from "./Notification";
import {resetStreak} from "../../api/api";
import {useNavigate} from "react-router-dom";

export default function Streak({user}) {
    const navigate = useNavigate();
    const [currentUser, setCurrentUser] = useState(user);

    const [notificationMessage, setNotificationMessage] = useState("");
    const [notificationVisibility, setNotificationVisibility] = useState(false);
    const [notificationProgressIsRendered, setNotificationProgressIsRendered] = useState(false);
    const [notificationTimer, setNotificationTimer] = useState(0);

    const displayNotification = (message, renderProgress, time) => {
        setNotificationMessage(message);
        setNotificationProgressIsRendered(renderProgress);
        setNotificationTimer(time);
        setNotificationVisibility(true);
        setTimeout(() => {
            setNotificationVisibility(false);
        }, time);
    }

    useEffect(() => {
        //console.log("last commit date " + currentUser.streak.lastCommitDate);
        const streakBroken = checkIfStreakHasBroken(currentUser.streak.lastCommitDate, currentUser.streak.currentStreak);

        if (streakBroken) {
            displayNotification("Commit streak lost!", true, 3000);

            resetStreak().then(updatedUser => {
                setCurrentUser(updatedUser);
            })
        }
    }, []);

    useEffect(() => {
        setCurrentUser(user);
    }, [user])

    return (
        <>
            <div id="userStreaksContainer">
                <h3>Your Streak:</h3>
                <div>
                    <div>
                        <p className="streakUnderline">Last Commit:</p>
                        <p>{convertDateToReadable(currentUser.streak.lastCommitDate)}</p>
                    </div>
                    <div>
                        <p className="streakUnderline">Current Streak:</p>
                        <p>{getStreakStartDateReadable(currentUser.streak.lastCommitDate, currentUser.streak.currentStreak)} to {convertDateToReadable(currentUser.streak.lastCommitDate)}</p>
                        <p>({formatNumber(currentUser.streak.currentStreak)} {(currentUser.streak.currentStreak === 1) ? "day" : "days"})</p>

                    </div>
                    <div>
                        <p className="streakUnderline">Best Streak:</p>
                        <p>{formatNumber(currentUser.streak.longestStreak)}</p>
                    </div>
                    <div>
                        <p id="streakCommitLogLink" onClick={() => navigate("/commit-log")}>View commits you've made
                            today</p>
                    </div>
                </div>
                <Notification message={notificationMessage} isVisible={notificationVisibility}
                              progressIsRendered={notificationProgressIsRendered} time={notificationTimer}
                              onClick={() => setNotificationVisibility(false)}/>
            </div>
        </>
    )
}