import "../../styles/Leaderboard.css"
import {useEffect, useState} from "react";
import {getCurrentUser, getLeaderboardData, getTotalNumberOfUsers} from "../../api/api";
import {useNavigate} from "react-router-dom";
import {formatNumber} from "../../utils/utilFuncs";

export default function Leaderboard() {
    const navigate = useNavigate();
    const [loading, setLoading] = useState(true);
    const [loggedIn, setLoggedIn] = useState(false);

    const [leaderboardData, setLeaderboardData] = useState([]);
    const [leaderboardOffset, setLeaderboardOffset] = useState(0);
    const [maxPages, setMaxPages] = useState(1);

    useEffect(() => {
        getCurrentUser().then(user => {
            if (user) {
                setLoggedIn(true)
            }
        })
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
            {(leaderboardData !== undefined && leaderboardData.length > 0) ? (
                <>
                    <div id="leaderboardTableWrapper">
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
                                <tr onClick={() => navigate("/profile", {state: {accountId: ranking.id}})}>
                                    <td>{index + 1}</td>
                                    <td className="leaderboardUsernameAndAvatarContainer"><img src={ranking.avatarUrl}
                                                                                               alt="Your GitHub account's profile picture"/>
                                        {ranking.username}</td>
                                    <td>{formatNumber(ranking.points)}</td>
                                    <td>{formatNumber(ranking.numOfCommits)}</td>
                                    <td>{formatNumber(ranking.currentStreak)}</td>
                                    <td>{formatNumber(ranking.longestStreak)}</td>
                                </tr>
                            )}

                            </tbody>
                        </table>
                    </div>

                    <div>
                        <p>Page {formatNumber(leaderboardOffset + 1)} out of {formatNumber(maxPages)} pages</p>
                    </div>
                    <div id="leaderboardControls">
                        <button onClick={() => setLeaderboardOffset(prevState => Math.max(prevState - 1, 0))}>←</button>
                        <button onClick={() => setLeaderboardOffset(0)}>Reset</button>
                        <button
                            onClick={() => setLeaderboardOffset(prevState => Math.min(prevState + 1, maxPages - 1))}>→
                        </button>
                    </div>
                    {(loggedIn) ? (
                        <p id="leaderboardLinkBack" onClick={() => navigate("/dashboard")}>Return back to dashboard</p>
                    ) : (
                        <p id="leaderboardLinkBack" onClick={() => navigate("/")}>
                            Return back to home page</p>
                    )}
                </>
            ) : (
                <p>No data retrieved from CommitQuest's database!</p>
            )}
        </div>)
}