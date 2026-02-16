import {useEffect, useState} from "react";
import {getCurrentUser} from "../api/api";
import UserProfile from "./UserProfile";
import GameProfile from "./GameProfile";
import Statistics from "./Statistics";
import "../styles/Dashboard.css";

export default function Dashboard() {
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        getCurrentUser().then(user => {
            setUser(user);
            setLoading(false);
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
            <div id="statistics">
                <Statistics user={user}/>
            </div>
        </div>
    )
}