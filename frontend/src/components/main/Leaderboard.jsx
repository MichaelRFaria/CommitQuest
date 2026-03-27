import "../../styles/Leaderboard.css"
import {useEffect, useState} from "react";
import {getLeaderboardData} from "../../api/api";

export default function Leaderboard() {
    const [loading, setLoading] = useState(true);
    const [leaderboardData, setLeaderboardData] = useState([]);

    useEffect(() => {
        getLeaderboardData().then(leaderboardData => {
            console.log(leaderboardData)
            setLeaderboardData(leaderboardData);
            setLoading(false);
        })
    }, []);

    if (loading) {
        return <p>Loading</p>
    }

    return (
        <div id="leaderboardContainer">
            <table>
                <thead>
                <tr>
                    <th>Position</th>
                    <th>Username</th>
                    <th>Points</th>
                </tr>
                </thead>

                <tbody>
                {leaderboardData.map((ranking, index) =>
                    <tr>
                        <td>{index + 1}</td>
                        <td>{ranking.username}</td>
                        <td>{ranking.points}</td>
                    </tr>
                )}

                </tbody>
            </table>
        </div>
    )
}