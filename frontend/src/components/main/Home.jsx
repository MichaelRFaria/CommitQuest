import {useEffect, useState} from "react";
import {useLocation, useNavigate} from "react-router-dom";
import {getCurrentUser} from "../../api/api";
import "../../styles/Home.css";
import Notification from "../sub/Notification";

export default function Home() {
    const navigate = useNavigate();
    const navPassedState = useLocation();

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
        getCurrentUser().then(user => {
            if (user) {
                navigate("/dashboard");
            }
        })
    }, []);

    useEffect(() => {
        if (navPassedState.state !== null) {
            displayNotification(navPassedState.state.message, true, 3000);
        }
    }, [navPassedState])

    return (
        <div id="homeContainer">
            <img id="homeAppLogo" src="/assets/app-logo.svg" alt="App logo"/>
            <div id="homeTitleSection">
                <h1>CommitQuest</h1>
                <p>Your journey to consistent coding starts here.</p>
            </div>

            <p id="homeDescription">CommitQuest turns your GitHub activity into a progression journey. Track commits,
                build streaks, and earn
                points as you develop real coding habits - helping new developers stay consistent and motivated.</p>


            <div id="homeNavLinksContainer">
                <button id="homeNavLink" onClick={() => navigate("/information")}><img
                    src="/assets/information-icon.svg" alt="Information icon"/>Information
                </button>
                <button id="homeNavLink" onClick={() => navigate("/leaderboard")}><img
                    src="/assets/leaderboard-icon.svg" alt="Leaderboard icon"/>Leaderboard
                </button>
            </div>

            <div id="homeLinksContainer">
                <a id="homeSignInLink" href="http://localhost:8080/oauth2/authorization/github-basic">
                    <button><img src="/assets/github-logo.svg" alt="GitHub logo"/>Sign in with GitHub</button>
                </a>
                <a id="homeSignInLink" href="http://localhost:8080/oauth2/authorization/github-repo">
                    <button><img src="/assets/github-logo.svg" alt="GitHub logo"/>Sign in with GitHub (grant access to
                        private
                        repositories)
                    </button>
                </a>
                <a href="https://github.com/settings/connections/applications/Ov23li7Vx86kyTsFDhpz"
                   id="homeReviewAccessLink">Review and revoke GitHub app access</a>
            </div>
            <Notification message={notificationMessage} isVisible={notificationVisibility}
                          progressIsRendered={notificationProgressIsRendered} time={notificationTimer}
                          onClick={() => setNotificationVisibility(false)}/>
        </div>
    )
}