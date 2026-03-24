import {useEffect} from "react";
import {useNavigate} from "react-router-dom";
import {getCurrentUser} from "../../api/api";
import "../../styles/Home.css";

export default function Home() {
    const navigate = useNavigate();

    useEffect(() => {
        getCurrentUser().then(user => {
            if (user) {
                navigate("/dashboard");
            }
        })
    }, []);

    return (
        <div id="homeContainer">
            <div id="homeTitleSection">
                <h1>CommitQuest</h1>
                <p>Your journey to consistent coding starts here.</p>
            </div>

            <p id="homeDescription">CommitQuest turns your GitHub activity into a progression journey. Track commits,
                build streaks, and earn
                points as you develop real coding habits - helping new developers stay consistent and motivated.</p>
            <p id="homeInformationLink" onClick={() => navigate("/information")}>Click me to find more information!</p> {/*todo this link sucks, maybe use navbar, but that would look ugly. something clean, simple*/}

            <div id="homeLinksContainer">
                <a id="homeSignInLink" href="http://localhost:8080/oauth2/authorization/github-basic">
                    <button><img src="/assets/github-logo.svg" alt="GitHub logo"/>Sign in with GitHub</button>
                </a>
                <a id="homeSignInLink" href="http://localhost:8080/oauth2/authorization/github-repo">
                    <button><img src="/assets/github-logo.svg" alt="GitHub logo"/>Sign in with GitHub (grant access to private
                        repositories)
                    </button>
                </a>
                <a href="https://github.com/settings/connections/applications/Ov23li7Vx86kyTsFDhpz" id="homeReviewAccessLink">Review and revoke GitHub app access</a>
            </div>
        </div>
    )
}