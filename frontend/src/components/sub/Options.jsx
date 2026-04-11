import {useLocation, useNavigate} from "react-router-dom";
import {useEffect, useRef, useState} from "react";
import {getScopes, syncGithubData, resetAccount, deleteAccount, checkSyncStatus} from "../../api/api";
import Notification from "./Notification";
import Alert from "./Alert";
import "../../styles/Options.css"

export default function Options({statsTimeframe, setStatsTimeframe, getStatistics}) {
    const [statsOffset, setStatsOffset] = useState(0);
    const [onlyScoring, setOnlyScoring] = useState(false);

    const refreshTimer = useRef(null);
    const [isSyncing, setIsSyncing] = useState(false);

    const [privateRepoStatusGranted, setPrivateRepoStatusGranted] = useState(false);

    const [notificationMessage, setNotificationMessage] = useState("");
    const [notificationVisibility, setNotificationVisibility] = useState(false);
    const [notificationProgressIsRendered, setNotificationProgressIsRendered] = useState(false);
    const [notificationTimer, setNotificationTimer] = useState(0);

    const [alertMessage, setAlertMessage] = useState("");
    const [alertVisibility, setAlertVisibility] = useState(false);
    const [alertAction1, setAlertAction1] = useState();
    const [alertAction2, setAlertAction2] = useState();


    const displayNotification = (message, renderProgress, time) => {
        setNotificationMessage(message);
        setNotificationProgressIsRendered(renderProgress);
        setNotificationTimer(time);
        setNotificationVisibility(true);
        setTimeout(() => {
            setNotificationVisibility(false);
        }, time);
    }

    const displayAlert = (message, action1, action2) => {
        setAlertMessage(message);
        setAlertAction1(() => action1);
        setAlertAction2(() => action2);
        setAlertVisibility(true);
    }

    const resetRefreshTimer = () => {
        if (refreshTimer.current !== null) {
            clearTimeout(refreshTimer.current);
        }
        refreshTimer.current = setTimeout(() => syncDataRef.current(), 99999990000); // 90000 default todo change this back
        //console.log("refresh")
    }

    useEffect(() => {
        resetRefreshTimer();
    }, []);

    // sync on component mount, refresh, etc
    // note: React.StrictMode in index.js causes this to be called twice, however db constraints prevent this from causing any issues as far as I can see
    useEffect(() => {
       syncData();
    }, []);

    const syncData = () => {
        if (isSyncing) return; // check if there is an ongoing synchronisation (frontend)

        setIsSyncing(true);

        checkSyncStatus().then(syncComplete => { // check if there is an ongoing synchronisation (backend check)
            if (syncComplete) {
                setNotificationVisibility(true);
                setNotificationProgressIsRendered(false);
                setNotificationMessage("Syncing data...")
                syncGithubData().then(async () => {
                    await getStatistics(statsTimeframe, statsOffset, onlyScoring)
                    displayNotification("Syncing complete!", true, 3000);
                    setIsSyncing(false);
                })
                resetRefreshTimer();
            } else {
                setIsSyncing(false);
            }
        })

    }

    const syncDataRef = useRef(syncData); // needed to ensure the auto sync timer has the correct instance/values of statsOffset and statsTimeframe at the time of call

    useEffect(() => {
        syncDataRef.current = syncData;
    });

    // helper method as parameters are lengthy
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

    const startResettingAccount = () => {
        const message = "This option will delete all information stored on CommitQuest's database about your repositories and commits. " +
            "Additionally, your score and streak will be reset. " +
            "This option will not delete your account. " +
            "This option should be used in order to fix any discrepancies in CommitQuest's data about your GitHub activity. " +
            "Your account must be re-synced before your activity is shown again. " +
            "Additionally, your points per commit, and by extension your total points, may be slightly lower as re-syncing your account will not take into account your past streaks and multipliers."
        const callResetAccount = async () => {
            setNotificationVisibility(true);
            setNotificationProgressIsRendered(false);
            setNotificationMessage("Resetting account...")
            setAlertVisibility(false);
            await resetAccount(); // add alt message based on result
            displayNotification("Account reset complete!", true, 3000);
            setInterval(() => {
                logout();
            },3000);
        }
        displayAlert(message, callResetAccount, () => setAlertVisibility(false));
    }

    const startDeletingAccount = () => {
        const message = "This option will delete all information stored on CommitQuest's database about your user, repositories and commits.";
        const callDeleteAccount = async () => {
            setNotificationVisibility(true);
            setNotificationProgressIsRendered(false);
            setNotificationMessage("Deleting account...")
            setAlertVisibility(false);
            await deleteAccount(); // add alt message based on result

            displayNotification("Account deletion complete!", true, 3000);
            setInterval(() => {
                logout();
            },3000);
        }
        displayAlert(message, callDeleteAccount, () => setAlertVisibility(false));
    }

    const logout = () => {
        window.location.href = "http://localhost:8080/logout";
    }

    useEffect(() => {
        getScopes().then(r => {
            console.log(r)
            setPrivateRepoStatusGranted(r[0].includes("repo"));
        })
    }, []);

    useEffect(() => {
        if (statsOffset !== 0) {
            setStatsOffset(0);
        }
    }, [statsTimeframe]);

    useEffect(() => {
        getStatistics(statsTimeframe, statsOffset, onlyScoring);
    }, [statsTimeframe, statsOffset, onlyScoring])

    return (
        <div id="optionsContainer">
            <div>
                <h3>Statistics Options:</h3>
                <button onClick={syncData}>Sync GitHub data</button>
                {(!privateRepoStatusGranted) ? (
                    <button onClick={grantPrivateRepoAccess}>Grant private repo access</button>
                ) : (
                    <p id="privateRepoAccessGrantedMessage">Private repo access granted</p>
                )}
                <label>
                    <p>Statistics timeframe:</p>
                    <select value={statsTimeframe} onChange={e => setStatsTimeframe(e.target.value)}>
                        <option value="daily">Daily</option>
                        <option value="weekly">Weekly</option>
                        <option value="monthly">Monthly</option>
                    </select>
                </label>
                <div id="optionsTimeControls">
                    <p>Timeframe offset:</p>
                    <div>
                        <button onClick={() => setStatsOffset(prevState => prevState - 1)}>←</button>
                        <button onClick={() => setStatsOffset(0)}>Reset</button>
                        <button onClick={() => setStatsOffset(prevState => prevState + 1)}>→</button>
                    </div>
                </div>
                <label title="Scoring commits are commits made only after the date you registered with CommitQuest">
                    <p>Scoring commits only:</p>
                    <input type="checkbox" checked={onlyScoring} onChange={(e) => setOnlyScoring(e.target.checked)}/>
                </label>
            </div>
            <div>
                <h3>Account Options:</h3>
                <button onClick={logout}>Log Out</button>
                <button id="deleteAndResetAccountOption" onClick={startResettingAccount}>Reset Account</button>
                <button id="deleteAndResetAccountOption" onClick={startDeletingAccount}>Delete Account</button>
            </div>

            <Notification message={notificationMessage} isVisible={notificationVisibility}
                          progressIsRendered={notificationProgressIsRendered} time={notificationTimer}
                          onClick={() => setNotificationVisibility(false)}/>

            <Alert message={alertMessage} isVisible={alertVisibility} action1={alertAction1}
                   action2={alertAction2} onClick={() => setAlertVisibility(false)}/>
        </div>
    )
}