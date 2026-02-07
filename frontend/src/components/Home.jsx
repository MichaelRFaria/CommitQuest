import {useEffect} from "react";
import {useNavigate} from "react-router-dom";
import {getCurrentUser} from "../api/api";
import "../styles/Home.css";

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
        <div>
            <h1>CommitQuest</h1>
            <p>App info here</p>
            {/*images of app, etc*/}

            <a href="http://localhost:8080/oauth2/authorization/github">Login with GitHub</a>
        </div>
    )
}