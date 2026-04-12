import {formatNumber} from "../../utils/utilFuncs";
import "../../styles/CommitLog.css"
import {useEffect, useState} from "react";
import {getCommitLogData, getCurrentUser} from "../../api/api";
import {useNavigate} from "react-router-dom";

// page displaying the logged-in user's commits that they have made today
export default function CommitLog() {
    const navigate = useNavigate();
    const [loading, setLoading] = useState(true);
    const [user, setUser] = useState(null);

    const [commitLogData, setCommitLogData] = useState([]);
    const [commitLogDataForPage, setCommitLogDataForPage] = useState([]);

    const [currPage, setCurrPage] = useState(1);
    const [maxPages, setMaxPages] = useState(1);

    // on component mount we get the user and their commits made today
    useEffect(() => {
        setLoading(true);

        // get user, if we get null, then the user needs to log in again, otherwise we store the user
        getCurrentUser().then(retrievedUser => {
            if (!retrievedUser) {
                navigate("/", {state: {message: "Please log in again"}}); // redirect to home page
            } else {
                setUser(retrievedUser);
            }
        })

        // get logged-in user's commits made today
        getCommitLogData().then(commitLogData => {
            //console.log(commitLogData)
            setCommitLogData(commitLogData);

            // if the data is valid, we calculate the max number of pages and get a slice of data for the current page
            if (commitLogData !== undefined && commitLogData.length > 0) {
                setMaxPages(Math.ceil(commitLogData.length / 10));
                setCommitLogDataForPage(commitLogData.slice((currPage - 1) * 10, currPage * 10));
            }
            setLoading(false);
        })
    }, []);

    // whenever the user changes page, we update the "slice" of data we are looking at
    useEffect(() => {
        setCommitLogDataForPage(commitLogData.slice((currPage - 1) * 10, currPage * 10));
    }, [currPage]);

    // helper function to allow the user to click on a commit and be redirected to the commit's page on GitHub
    const openCommitInBrowser = (shaHash, repoName) => {
        // links to commits look like: https://github.com/MichaelRFaria/CommitQuest/commit/4c7ffe32c9dca45bd463a562e84799eb6ff6545b
        window.location.href = `https://github.com/${user.githubUsername}/${repoName}/commit/${shaHash}`
    }

    // if we are loading, display a loading message
    if (loading) {
        return <p>Loading</p>
    }

    return (
        <div id="commitLogContainer">
            {/* if the user has made commits today, display them, otherwise display an appropriate message */}
            {(commitLogData !== undefined && commitLogData.length > 0) ? (
                <>
                    <div id="commitLogTableWrapper">
                        <table>
                            <thead>
                            <tr>
                                <th>Number</th>
                                <th>Repository</th>
                                <th>Additions</th>
                                <th>Deletions</th>
                                <th>Points Awarded</th>
                            </tr>
                            </thead>

                            <tbody>
                            {commitLogDataForPage !== undefined && commitLogDataForPage.map((commitLog, index) =>
                                <tr onClick={() => openCommitInBrowser(commitLog.shaHash, commitLog.repoName)}>
                                    <td>{((currPage - 1) * 10 ) + index + 1}</td>
                                    <td>{commitLog.repoName}</td>
                                    <td>{formatNumber(commitLog.additions)}</td>
                                    <td>{formatNumber(commitLog.deletions)}</td>
                                    <td>{formatNumber(commitLog.pointsAwarded)}</td>
                                </tr>
                            )}
                            </tbody>
                        </table>
                    </div>
                    <div>
                        <p>Page {formatNumber(currPage)} out of {formatNumber(maxPages)} pages</p>
                    </div>
                    <div id="commitLogControls">
                        <button onClick={() => setCurrPage(prevState => Math.max(prevState - 1, 1))}>←</button>
                        <button onClick={() => setCurrPage(prevState => Math.min(prevState + 1, maxPages))}>→
                        </button>
                    </div>
                </>
            ) : (
                <p>No commits made today! Please make some commits and ensure you have synchronised them with
                    CommitQuest!</p>
            )}
            <p id="commitLogLinkBack" onClick={() => navigate("/dashboard")}>Return back to dashboard</p>
        </div>
    )
}