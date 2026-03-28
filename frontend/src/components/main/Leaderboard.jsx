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
                    <th>Number of Commits</th>
                    <th>Current Streak</th>
                    <th>Longest Streak</th>
                </tr>
                </thead>

                <tbody>
                {leaderboardData.map((ranking, index) =>
                    <tr>
                        <td>{index + 1}</td>
                        <td className="leaderboardUsernameAndAvatarContainer"><img src={ranking.avatarUrl} alt="Your GitHub account's profile picture"/>
                            {ranking.username}</td>
                        <td>{ranking.points}</td>
                        <td>{ranking.numOfCommits}</td>
                        <td>{ranking.currentStreak}</td>
                        <td>{ranking.longestStreak}</td>
                    </tr>
                )}

                </tbody>
            </table>
        </div>
    )
}