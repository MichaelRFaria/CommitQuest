import "../../styles/Profile.css"
import {useEffect, useState} from "react";
import {
    getCodeChangeCountFromUser,
    getCommitCountFromUser,
    getCurrentUser,
    getTotalNumberOfUsers, getUser,
    getUserRanking
} from "../../api/api";
import {convertDateToReadable, formatNumber} from "../../utils/utilFuncs";
import {getStreakStartDateReadable} from "../../utils/streakFuncs";
import {
    calculateLeaderboardPercentile,
    calculatePlayerLevel
} from "../../utils/gameProfileFuncs";
import {useLocation, useNavigate} from "react-router-dom";

// profile page
export default function Profile() {
    const navigate = useNavigate();
    const navPassedState = useLocation();  // state passed from navigation to this page
    const [loading, setLoading] = useState(true);

    const [user, setUser] = useState(null);

    // user's statistics
    const [userRanking, setUserRanking] = useState(1);
    const [numberOfUsers, setNumberOfUsers] = useState(1);
    const [totalCommits, setTotalCommits] = useState(0);
    const [codeChanges, setCodeChanges] = useState({additions: 0, deletions: 0});


    // get user (to retrieve user's profile data) and total number of users (to calculate their position on the leaderboard)
    useEffect(() => {
        // console.log("getting user")

        // if navPassedState.state is not null then we must have navigated to this page by clicking on one of the users on the leaderboard
        if (navPassedState.state !== null) {
            // get user, if they don't exist, then navigate to the home page
            getUser(navPassedState.state.accountId).then(retrievedUser => {
                if (!retrievedUser) {
                    navigate("/", {state: {message: "User does not exist!"}}); // re-direct to home page
                } else {
                    setUser(retrievedUser)
                }
            })
        } else { // otherwise we the user must be logged-in and trying to get view their own profile
            // get user, if user is null, then their session must have expired, they must log in again
            getCurrentUser().then(retrievedUser => {
                // console.log("retrieved user: " + retrievedUser)
                if (!retrievedUser) {
                    navigate("/", {state: {message: "Please log in again"}}); // re-direct to home page
                } else {
                    setUser(retrievedUser)
                }
                // console.log("user in state: " + user)
            })
        }

        // get total number of users registered to CommitQuest to calculate the user's ranking on the leaderboard
        getTotalNumberOfUsers().then(numberOfUsers => {
            //console.log(numberOfUsers)
            setNumberOfUsers(numberOfUsers)
        })
        setLoading(false);
    }, []);

    // when user changes (user has been retrieved and saved the state) then we can attempt to retrieve the user's profile data
    useEffect(() => {
        if (user !== null) {
            // get user's ranking on the leaderboard
            getUserRanking(user.githubId).then(userRanking => {
                //console.log(userRanking)
                setUserRanking(userRanking)
            })

            // get user's total number of commits
            getCommitCountFromUser(user.githubId).then(commitCount => {
                setTotalCommits(commitCount);
            })

            // get user's total number of code changes
            getCodeChangeCountFromUser(user.githubId).then(codeChanges => {
                setCodeChanges(codeChanges);
            })
        }
        // console.log(codeChanges)
        setLoading(false);
    }, [user]);

    // if we are loading, user has not been retrieved yet, or their profile stats haven't been retrieved yet, then display a loading message
    if (loading || user === null || codeChanges === null || totalCommits === null) {
        return <p>Loading</p>
    }

    return (
        <>
            {/* if we don't have a state passed into this component via navigation, then we must have came to this page via the dashboard, therefore we create a link back to the dashboard,
             otherwise we must have come from the leaderboard (which passes a state) therefore create a link back to the leaderboard */}
            {(navPassedState.state === null) ? (
                <p id="profileLinkBack" onClick={() => navigate("/dashboard")}>Return to dashboard</p>
            ) : (
                <p id="profileLinkBack" onClick={() => navigate("/leaderboard")}>Return to leaderboard</p>
            )}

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
                            <h1>{formatNumber(calculatePlayerLevel(user.totalPoints))}</h1>
                        </div>
                        <p>Lifetime Points Accumulated:<br/> {formatNumber(user.totalPoints)}</p>
                        <div id="gameProfilePointsAndRank">
                            <p>Ranked {formatNumber(userRanking)} out
                                of {formatNumber(numberOfUsers)} (top {calculateLeaderboardPercentile(userRanking, numberOfUsers)}%)</p>
                            {(navPassedState.state === null) && (
                                <p id="gameProfileLeaderboardLink" onClick={() => navigate("/leaderboard")}>View
                                    leaderboard</p>
                            )}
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
                            <p>({formatNumber(user.streak.currentStreak)} {(user.streak.currentStreak === 1) ? "day" : "days"})</p>
                        </div>
                        <div>
                            <p>Best Streak:</p>
                            <p>{formatNumber(user.streak.longestStreak)}</p>
                        </div>
                    </div>
                </div>
                <div id="profileStatsSection">
                    <h2>Code Statistics</h2>
                    <div className="profileInfoSection">
                        <p>Total commits:<br/>{formatNumber(totalCommits)}</p>
                        <p>Total lines of code added:<br/>{formatNumber(codeChanges.additions)}</p>
                        <p>Total lines of code deleted:<br/>{formatNumber(codeChanges.deletions)}</p>
                    </div>
                </div>
            </div>
        </>
    )
}