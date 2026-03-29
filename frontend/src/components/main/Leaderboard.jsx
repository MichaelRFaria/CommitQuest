import "../../styles/Leaderboard.css"
import {useEffect, useState} from "react";
import {getLeaderboardData, getTotalNumberOfUsers} from "../../api/api";

export default function Leaderboard() {
    const [loading, setLoading] = useState(true);
    const [leaderboardData, setLeaderboardData] = useState([]);
    const [leaderboardOffset, setLeaderboardOffset] = useState(0);
    const [maxPages, setMaxPages] = useState(1);

    useEffect(() => {
        getLeaderboardData(leaderboardOffset).then(leaderboardData => {
            console.log(leaderboardData)
            setLeaderboardData(leaderboardData);
            setLoading(false);
        })
        getTotalNumberOfUsers().then(numOfUsers => {
            setMaxPages(Math.ceil(numOfUsers / 10));
        })
    }, []);

    useEffect(() => {
        setLoading(true);
        getLeaderboardData(leaderboardOffset).then(leaderboardData => {
            //console.log(leaderboardOffset);
            //console.log(leaderboardData);
            setLeaderboardData(leaderboardData);
            setLoading(false);
        })
    }, [leaderboardOffset]);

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
                {leaderboardData !== undefined && leaderboardData.map((ranking, index) =>
                    <tr>
                        <td>{index + 1}</td>
                        <td className="leaderboardUsernameAndAvatarContainer"><img src={ranking.avatarUrl}
                                                                                   alt="Your GitHub account's profile picture"/>
                            {ranking.username}</td>
                        <td>{ranking.points}</td>
                        <td>{ranking.numOfCommits}</td>
                        <td>{ranking.currentStreak}</td>
                        <td>{ranking.longestStreak}</td>
                    </tr>
                )}

                </tbody>
            </table>
            <div>
                <p>Page {leaderboardOffset + 1} out of {maxPages} pages</p>
            </div>
            <div id="leaderboardControls">
                <button onClick={() => setLeaderboardOffset(prevState => Math.max(prevState - 1, 0))}>←</button>
                <button onClick={() => setLeaderboardOffset(0)}>Reset</button>
                <button onClick={() => setLeaderboardOffset(prevState => Math.min(prevState + 1, maxPages - 1))}>→
                </button>
            </div>
        </div>
    )
}