import {useEffect, useState} from "react";
import {getCurrentUser} from "../api/api";
import Profile from "./Profile";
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
        <Profile user={user}/>
    )
}