import {useEffect, useState} from "react";
import {useLocation, useNavigate} from "react-router-dom";
import {getCurrentUser} from "../../api/api";
import "../../styles/Home.css";
import Notification from "../sub/Notification";
import Alert from "../sub/Alert";

// home page
export default function Home() {
    const navigate = useNavigate();
    const navPassedState = useLocation(); // state passed from navigation to this page

    // notification controls
    const [notificationMessage, setNotificationMessage] = useState("");
    const [notificationVisibility, setNotificationVisibility] = useState(false);
    const [notificationProgressIsRendered, setNotificationProgressIsRendered] = useState(false);
    const [notificationTimer, setNotificationTimer] = useState(0);

    // alert controls
    const [alertMessage, setAlertMessage] = useState("");
    const [alertVisibility, setAlertVisibility] = useState(false);
    const [alertAction1, setAlertAction1] = useState();
    const [alertAction2, setAlertAction2] = useState();

    // helper method to display a notification given a message and timer
    const displayNotification = (message, renderProgress, time) => {
        setNotificationMessage(message);
        setNotificationProgressIsRendered(renderProgress);
        setNotificationTimer(time);
        setNotificationVisibility(true);
        setTimeout(() => {
            setNotificationVisibility(false);
        }, time);
    }

    // helper method to display an alert given a message and actions
    const displayAlert = (message, action1, action2) => {
        setAlertMessage(message);
        setAlertAction1(() => action1);
        setAlertAction2(() => action2);
        setAlertVisibility(true);
    }

    // helper method to display alert when selecting "grant private repos" as parameters are lengthy
    const grantPrivateRepoAccess = () => {
        const message = "Warning: This uses GitHub's \"repo\" scope, labelled as \"Full control of private repositories.\" " +
            "You should know that while this permission technically allows a wide range of actions, CommitQuest will only use it to read private repository metadata and metadata of commits stored in private repositories. " +
            "CommitQuest will never create, modify or delete any of your repositories or code. " +
            "If you are not comfortable with CommitQuest being granted this permission, please cancel this action.";
        const getGitHubPermissions = () => {
            window.location.href = "http://localhost:8080/oauth2/authorization/github-repo"
        }
        displayAlert(message, getGitHubPermissions, () => setAlertVisibility(false));
    }

    // on component mount, if the user is already logged-in, re-direct them to the dashboard
    useEffect(() => {
        getCurrentUser().then(user => {
            if (user) {
                navigate("/dashboard"); // re-direct to dashboard
            }
        })
    }, []);

    // if the router has redirected the user to this page, check for a message, if there is a message then display it as a notification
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

            <p id="homeDescription">CommitQuest transforms your GitHub activity into a progression-driven experience.
                Track commits,
                build streaks, and earn
                points as you code - helping you stay consistent, motivated and grow professional development
                habits.</p>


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
                <a id="homeSignInLink">
                    <button onClick={grantPrivateRepoAccess}><img src="/assets/github-logo.svg" alt="GitHub logo"/>Sign
                        in with GitHub (grant access to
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

            <Alert message={alertMessage} isVisible={alertVisibility} action1={alertAction1}
                   action2={alertAction2} onClick={() => setAlertVisibility(false)}/>
        </div>
    )
}