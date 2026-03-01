import {useEffect, useState} from "react";
import {useNavigate} from "react-router-dom";
import {getCurrentUser} from "../api/api";
import UserProfile from "./UserProfile";
import GameProfile from "./GameProfile";
import Statistics from "./Statistics";
import Options from "./Options";
import "../styles/Dashboard.css";

export default function Dashboard() {
    const navigate = useNavigate();
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        getCurrentUser().then(user => {
            if (!user) {
                navigate("/");
                // todo add error message, need to login etc
            } else {
                setUser(user);
                setLoading(false);
            }
        })
    }, []);

    if (loading) {
        return <p>Loading</p>
    }

    return (
        <div id="dashboardContainer">
            <div id="gameProfile">
                <GameProfile user={user}/>
            </div>
            <div id="userProfile">
                <UserProfile user={user}/>
            </div>
            <div id="options">
                <Options user={user}/>
            </div>
            <div id="statistics">
                <Statistics user={user}/>
            </div>
        </div>
    )
}