import "../../styles/Profile.css"
import {useEffect, useState} from "react";
import {
    getCodeChangeCountFromUser,
    getCommitCountFromUser,
    getCurrentUser,
    getTotalNumberOfUsers,
    getUserRanking
} from "../../api/api";
import {convertDateToReadable} from "../../utils/utilFuncs";
import {getStreakStartDateReadable} from "../../utils/streakFuncs";
import {
    calculateLeaderboardPercentile,
    calculatePlayerLevel
} from "../../utils/gameProfileFuncs";
import {useNavigate} from "react-router-dom";

// use useLocation to pass in prop to add viewing of other peoples profiles
//     const navPassedState = useLocation();
//   useEffect only gets current user if navPassedState is null, otherwise get user using that state (id/user obj)
export default function Profile() {
    const navigate = useNavigate();
    const [loading, setLoading] = useState(true);

    const [user, setUser] = useState(null);

    const [userRanking, setUserRanking] = useState(1);
    const [numberOfUsers, setNumberOfUsers] = useState(1);
    const [totalCommits, setTotalCommits] = useState(0);
    const [codeChanges, setCodeChanges] = useState({additions: 0, deletions: 0});


    useEffect(() => {
        // console.log("getting user")
        getCurrentUser().then(retrievedUser => {
            // console.log("retrieved user: " + retrievedUser)
            setUser(retrievedUser);
            // console.log("user in state: " + user)
        })
        getUserRanking().then(userRanking => {
            //console.log(userRanking)
            setUserRanking(userRanking)
        })
        getTotalNumberOfUsers().then(numberOfUsers => {
            //console.log(numberOfUsers)
            setNumberOfUsers(numberOfUsers)
        })
        setLoading(false);
    }, []);

    useEffect(() => {
        if (user !== null) {
            getCommitCountFromUser(user.githubId).then(commitCount => {
                setTotalCommits(commitCount);
            })
            getCodeChangeCountFromUser(user.githubId).then(codeChanges => {
                setCodeChanges(codeChanges);
            })
        }
        // console.log(codeChanges)
        setLoading(false);
    }, [user]);

    if (loading || user === null || codeChanges === null) {
        return <p>Loading</p>
    }

    return (
        <>
            <div id="profileContainer">
                <div id="profileUserSection">
                    <h2>User</h2>
                    <div className="profileInfoSection">
                        <img src={user.avatarUrl} alt="GitHub account's profile picture"/>
                        <p>{user.githubUsername}</p>
                        <p>Registered to CommitQuest on:<br/>{convertDateToReadable(user.createdAt)}</p>
                        <a href={`https://github.com/${user.githubUsername}`}>Check out their GitHub account here!</a>
                    </div>
                </div>
                <div id="profileLevelSection">
                    <h2>Level and Points</h2>
                    <div className="profileInfoSection">
                        <div id="gameProfileLevelContainer">
                            <h3>Level</h3>
                            <h1>{calculatePlayerLevel(user.totalPoints)}</h1>
                        </div>
                        <p>Lifetime Points Accumulated:<br/> {user.totalPoints}</p>
                        <div id="gameProfilePointsAndRank">
                            <p>Ranked {userRanking} out
                                of {numberOfUsers} (top {calculateLeaderboardPercentile(userRanking, numberOfUsers)}%)</p>
                            <p id="gameProfileLeaderboardLink" onClick={() => navigate("/leaderboard")}>View
                                leaderboard</p>
                        </div>
                    </div>
                </div>
                <div id="profileStreakSection">
                    <h2>Streak</h2>
                    <div className="profileInfoSection">
                        <div>
                            <p>Last Commit:</p>
                            <p>{convertDateToReadable(user.streak.lastCommitDate)}</p>
                        </div>
                        <div>
                            <p>Current Streak:</p>
                            <p>{getStreakStartDateReadable(user.streak.lastCommitDate, user.streak.currentStreak)} to {convertDateToReadable(user.streak.lastCommitDate)}</p>
                            <p>({user.streak.currentStreak} {(user.streak.currentStreak === 1) ? "day" : "days"})</p>
                        </div>
                        <div>
                            <p>Best Streak:</p>
                            <p>{user.streak.longestStreak}</p>
                        </div>
                    </div>
                </div>
                <div id="profileStatsSection">
                    <h2>Code Statistics</h2>
                    <div className="profileInfoSection">
                        <p>Total commits:<br/>{totalCommits}</p>
                        <p>Total lines of code added:<br/>{codeChanges.additions}</p>
                        <p>Total lines of code deleted:<br/>{codeChanges.deletions}</p>
                    </div>
                </div>
            </div>
        </>
    )
}