import "../../styles/UserProfile.css";
import {convertDateToReadable} from "../../utils/utilFuncs";

export default function UserProfile({user}) {
    return (
        <div id="userProfileContainer">
            <img src={user.avatarUrl} alt="Your GitHub account's profile picture"/>
            <p id="username">{user.githubUsername}</p>
            <p id="registrationDate">Registered to CommitQuest on:<br/>{convertDateToReadable(user.createdAt)}</p>
        </div>
    )
}