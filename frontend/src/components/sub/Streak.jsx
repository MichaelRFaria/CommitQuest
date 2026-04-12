import "../../styles/Streak.css"
import {
    convertDateToReadable, formatNumber,
} from "../../utils/utilFuncs";
import {checkIfStreakHasBroken, getStreakStartDateReadable} from "../../utils/streakFuncs";
import {useEffect, useState} from "react";
import Notification from "./Notification";
import {resetStreak} from "../../api/api";
import {useNavigate} from "react-router-dom";

// component that shows the user's commit streak information
export default function Streak({user}) {
    const navigate = useNavigate();
    const [currentUser, setCurrentUser] = useState(user);

    // notification controls
    const [notificationMessage, setNotificationMessage] = useState("");
    const [notificationVisibility, setNotificationVisibility] = useState(false);
    const [notificationProgressIsRendered, setNotificationProgressIsRendered] = useState(false);
    const [notificationTimer, setNotificationTimer] = useState(0);

    // helper method to display notification
    const displayNotification = (message, renderProgress, time) => {
        setNotificationMessage(message);
        setNotificationProgressIsRendered(renderProgress);
        setNotificationTimer(time);
        setNotificationVisibility(true);
        setTimeout(() => {
            setNotificationVisibility(false);
        }, time);
    }

    // on component mount, check if the user's streak hsa been broken. if it has then reset user's streak and get the updated user
    useEffect(() => {
        //console.log("last commit date " + currentUser.streak.lastCommitDate);

        // check if streak has been broken
        const streakBroken = checkIfStreakHasBroken(currentUser.streak.lastCommitDate, currentUser.streak.currentStreak);

        // if streak has been broken, display appropriate message, and reset user's streak
        if (streakBroken) {
            displayNotification("Commit streak broken!", true, 3000);

            resetStreak().then(updatedUser => {
                setCurrentUser(updatedUser);
            })
        }
    }, []);

    // if the user passed to this component as a prop changes (user), we update this components version user state (currentUser)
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