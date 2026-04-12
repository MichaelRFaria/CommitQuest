import "../../styles/UserProfile.css";
import {convertDateToReadable} from "../../utils/utilFuncs";
import {useNavigate} from "react-router-dom";

// component to display the user's general profile information
export default function UserProfile({user}) {
    const navigate = useNavigate();

    return (
        <div id="userProfileContainer">
            <img src={user.avatarUrl} alt="Your GitHub account's profile picture"/>
            <p id="username">{user.githubUsername}</p>
            <p id="registrationDate">Registered to CommitQuest on:<br/>{convertDateToReadable(user.createdAt)}</p>
            <p id="userProfileProfileLink" onClick={() => navigate("/profile")}>View expanded profile</p>
        </div>
    )
}