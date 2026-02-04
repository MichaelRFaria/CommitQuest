import '../styles/Profile.css'
import {useEffect, useState} from "react";
import {getCurrentUser} from "../api/api";

export default function Profile() {
    const [user, setUser] = useState(null);
    const [loading, setLoading] = useState(true);

    const fetchUser = async () => {
        const result = await getCurrentUser();
        setUser(result);
    };

    useEffect(() => {
        fetchUser();
        setLoading(false);
    }, []);


    return (
        <div>
            {(loading) ? (
                <p>Loading</p>
            ) : (!user) ? (
                <div>
                    <p>Please log in:</p>
                    <a href={"/oauth2/authorization/github"}>Login with Github</a>
                </div>
            ) : <div>
                <p>{user.id}</p>
                <p>{user.githubId}</p>
                <p>{user.githubUsername}</p>
                <img src={user.avatarUrl}/>
                <p>{user.totalPoints}</p>
                <p>{user.createdAt}</p>
            </div>}
        </div>
    )
}