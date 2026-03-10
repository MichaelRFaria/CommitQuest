import {useEffect, useState} from "react";
import {getScopes, syncGithubData} from "../../api/api";
import Notification from "./Notification";
import "../../styles/Options.css"

export default function Options({user, getStatistics}) {
    const [statsTimeframe, setStatsTimeframe] = useState("daily");
    const [statsOffset, setStatsOffset] = useState(0);

    const [privateRepoStatusGranted, setPrivateRepoStatusGranted] = useState(false);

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

    const syncData = () => {
        setNotificationVisibility(true);
        setNotificationProgressIsRendered(false);
        setNotificationMessage("Syncing data...")
        syncGithubData().then(async r => {
            await getStatistics(statsTimeframe, statsOffset)
            displayNotification("Syncing complete!", true, 3000);
        })
    }

    useEffect(() => {
        getScopes().then(r => {
            console.log(r)
            setPrivateRepoStatusGranted(r[0].includes("repo"));
        })
    }, []);

    useEffect(() => {
        setStatsOffset(0);
        getStatistics(statsTimeframe, statsOffset);
    }, [statsTimeframe]);

    useEffect(() => {
        getStatistics(statsTimeframe, statsOffset);
    }, [statsOffset]);


    return (
        <div id="optionsContainer">
            <div>
                <h3>Statistics Options:</h3>
                <button onClick={syncData}>Sync GitHub data</button>
                {(!privateRepoStatusGranted) ? (
                    <a id="privateAccessGrantLink" style={{margin: '0'}}
                       href="http://localhost:8080/oauth2/authorization/github-repo">
                        <button>Grant private repo access</button>
                    </a>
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
                <label id="optionsTimeControls">
                    <p>Timeframe offset:</p>
                    <div>
                        <button onClick={() => setStatsOffset(prevState => prevState - 1)}>←</button>
                        <button onClick={() => setStatsOffset(0)}>Reset</button>
                        <button onClick={() => setStatsOffset(prevState => prevState + 1)}>→</button>
                    </div>
                </label>
                <label title="Scoring commits are commits made only after the date you registered with CommitQuest">
                    <p>Scoring commits only:</p>
                    <input type="checkbox" value="scoring"/>
                </label>
            </div>
            <div>
                <h3>Account Options:</h3>
                <button>Log Out</button>
                <button id="deleteAndResetAccountOption">Reset Account</button>
                <button id="deleteAndResetAccountOption">Delete Account</button>
            </div>
            <Notification message={notificationMessage} isVisible={notificationVisibility} progressIsRendered={notificationProgressIsRendered} time={notificationTimer}
                          onClick={() => setNotificationVisibility(false)}/>
        </div>
    )
}