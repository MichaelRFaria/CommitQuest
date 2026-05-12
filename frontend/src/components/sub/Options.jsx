import {useEffect, useRef, useState} from "react";
import {getScopes, syncGithubData, resetAccount, deleteAccount, checkSyncStatus} from "../../api/api";
import Notification from "./Notification";
import Alert from "./Alert";
import "../../styles/Options.css"
import {timeFrequencyToTimeUnit} from "../../utils/utilFuncs";

// component that provides several options to modify statistics shown and make some changes to your account
export default function Options({statsTimeframe, setStatsTimeframe, getStatistics}) {
    // statistics parameters
    const [statsOffset, setStatsOffset] = useState(0);
    const [onlyScoring, setOnlyScoring] = useState(false);

    // timer for automatic synchronisation
    const refreshTimer = useRef(null);

    // frontend check for if synchronisation is already in progress
    const [isSyncing, setIsSyncing] = useState(false);

    // flag to see if "repo" scope has been granted to CommitQuest
    const [privateRepoStatusGranted, setPrivateRepoStatusGranted] = useState(false);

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

    // helper to display notification
    const displayNotification = (message, renderProgress, time) => {
        setNotificationMessage(message);
        setNotificationProgressIsRendered(renderProgress);
        setNotificationTimer(time);
        setNotificationVisibility(true);
        setTimeout(() => {
            setNotificationVisibility(false);
        }, time);
    }

    // helper to display alert
    const displayAlert = (message, action1, action2) => {
        setAlertMessage(message);
        setAlertAction1(() => action1);
        setAlertAction2(() => action2);
        setAlertVisibility(true);
    }

    // function to refresh automatic synchronisation timer
    const resetRefreshTimer = () => {
        if (refreshTimer.current !== null) {
            clearTimeout(refreshTimer.current);
        }
        refreshTimer.current = setTimeout(() => syncDataRef.current(), 180000); // 3 minutes
        //console.log("refresh")
    }

    useEffect(() => {
        resetRefreshTimer();
    }, []);

    // sync user's GitHub data with CommitQuest database on component mount, refresh, etc
    useEffect(() => {
       syncData();
    }, []);

    // method to start synchronising the user's GitHub data with CommitQuest's database
    const syncData = () => {
        if (isSyncing) return; // check if there is an ongoing synchronisation, if there is then don't sync (frontend check)

        setIsSyncing(true); // set sync in progress flag to true

        checkSyncStatus().then(syncComplete => { // check if there is an ongoing synchronisation (backend check)
            // if there is no sync in progress then we start to sync
            if (syncComplete) {
                // display sync in progress notification
                setNotificationVisibility(true);
                setNotificationProgressIsRendered(false);
                setNotificationMessage("Syncing data...")

                // start syncing data in backend
                syncGithubData().then(async () => {
                    // once sync is complete we need to re-get the statistics and analytics shown on the dashboard
                    await getStatistics(statsTimeframe, statsOffset, onlyScoring)

                    // display sync complete notification and set sync in progress flag to false
                    displayNotification("Syncing complete!", true, 3000);
                    setIsSyncing(false);
                })

                // reset automatic sync timer following synchronisation
                resetRefreshTimer();
            // if the backend states that a sync is already in progress, set the sync in progress flag to true
            } else {
                setIsSyncing(false);
            }
        })
    }

    // needed to ensure the auto sync timer has the correct instance/values of statsOffset and statsTimeframe at the time of call (prevents function call with stale parameters)
    const syncDataRef = useRef(syncData);

    // update sync function reference when necessary
    useEffect(() => {
        syncDataRef.current = syncData;
    });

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

    // helper method to display alert when selecting "reset account" as parameters are lengthy
    const startResettingAccount = () => {
        const message = "This option will delete all information stored on CommitQuest's database about your repositories and commits. " +
            "Additionally, your score and streak will be reset. " +
            "This option will not delete your account. " +
            "This option should be used in order to fix any discrepancies in CommitQuest's data about your GitHub activity. " +
            "Your account must be re-synced before your activity is shown again. " +
            "Additionally, your points per commit, and by extension your total points, may be slightly lower as re-syncing your account will not take into account your past streaks and multipliers."

        // method to start resetting account
        const callResetAccount = async () => {
            // display account reset in progress notification
            setNotificationVisibility(true);
            setNotificationProgressIsRendered(false);
            setNotificationMessage("Resetting account...")
            setAlertVisibility(false);

            // start resetting account
            await resetAccount();

            // display account reset complete notification and logout user
            displayNotification("Account reset complete!", true, 1000);
            setInterval(() => {
                logout(); // logout user
            },1000);
        }
        displayAlert(message, callResetAccount, () => setAlertVisibility(false));
    }

    // helper method to display alert when selecting "delete account" as parameters are lengthy
    const startDeletingAccount = () => {
        const message = "This option will delete all information stored on CommitQuest's database about your user, repositories and commits.";

        // method to start resetting account
        const callDeleteAccount = async () => {
            // display account deletion in progress notification
            setNotificationVisibility(true);
            setNotificationProgressIsRendered(false);
            setNotificationMessage("Deleting account...")
            setAlertVisibility(false);

            // start deleting  account
            await deleteAccount();

            // display account delete complete notification and logout user
            displayNotification("Account deletion complete!", true, 1000);
            setInterval(() => {
                logout(); // logout user
            },1000);
        }
        displayAlert(message, callDeleteAccount, () => setAlertVisibility(false));
    }

    // helper method to direct user to backend logout endpoint
    const logout = () => {
        window.location.href = "http://localhost:8080/logout";
    }

    // on component mount, check if the user has granted "repo" scope to CommitQuest
    useEffect(() => {
        getScopes().then(r => {
            //console.log(r)
            setPrivateRepoStatusGranted(r[0].includes("repo"));
        })
    }, []);

    // whenever the stats timeframe changes, we reset the stats offset to 0, effectively resetting the view to the current date
    useEffect(() => {
        if (statsOffset !== 0) {
            setStatsOffset(0);
        }
    }, [statsTimeframe]);

    // whenever any of the stats parameters change, we re-get the statistics from the database
    useEffect(() => {
        getStatistics(statsTimeframe, statsOffset, onlyScoring);
    }, [statsTimeframe, statsOffset, onlyScoring])

    return (
        <div id="optionsContainer">
            <div>
                <h3>Statistics Options:</h3>
                <button onClick={syncData}>Sync GitHub data</button>
                {/* if user has already granted CommitQuest access to private repositories then we disable this button */}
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
                    <p>Offset = {timeFrequencyToTimeUnit(statsOffset, statsTimeframe)}</p>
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