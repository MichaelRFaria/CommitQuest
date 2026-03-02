import "../styles/Options.css"
import {syncGithubData} from "../api/api";

export default function Options({user}) {
    return (
        <div id="optionsContainer">
            <div>
                <h3>Statistics Options:</h3>
                <button onClick={syncGithubData}>Sync GitHub data</button>
                <label>
                    <p>Statistics timeframe:</p>
                    <select>
                        <option value="daily">Daily</option>
                        <option value="weekly">Weekly</option>
                        <option value="monthly">Monthly</option>
                        <option value="overall">Overall</option>
                    </select>
                </label>
                <label title="Scoring commits are commits made only after the date you registered with CommitQuest">
                    <p>Scoring commits only:</p>
                    <input type="checkbox" value="scoring"/>
                </label>
            </div>
            <div>
                <h3>Account Options:</h3>
                <button>Log Out</button>
                <button id="logOutOption">Delete Account</button>
            </div>
        </div>
    )
}