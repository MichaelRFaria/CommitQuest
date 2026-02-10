import "../styles/Profile.css";

export default function Profile({user}) {
    return (
        <div>
            <p>{user.id}</p>
            <p>{user.githubId}</p>
            <p>{user.githubUsername}</p>
            <img src={user.avatarUrl} alt="Your GitHub account's profile picture"/>
            <p>{user.totalPoints}</p>
            <p>{user.createdAt}</p>
        </div>
    )
}