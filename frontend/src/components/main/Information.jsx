import {useNavigate} from "react-router-dom";
import "../../styles/Information.css"

export default function Information() {
    const navigate = useNavigate();

    //todo add link or similar back to home page
    return (
        <div id="informationContainer">
            <div>
                <h1>Overview</h1>
                <p>text</p>
            </div>
            <div>
                <h1>CommitQuest's Story</h1>
                <p>text</p>
            </div>
            <div>
                <h1>Features</h1>
                <p>text</p>
            </div>
            <div>
                <h1>How it works</h1>
                <p>text</p>
            </div>
            <div>
                <h1>The points and leveling system</h1>
                <p>text</p>
            </div>
            <div>
                <h1>Privacy and Data Usage</h1>
                <p>text</p>
            </div>
            <div>
                <h1>Disclaimers</h1>
                <p>text</p>
            </div>
            <div>
                <h1>The Future</h1>
                <p>text</p>
            </div>
        </div>
    )
}