import "../styles/UserProfile.css";

export default function UserProfile({user}) {
    return (
        <>
            <p>{user.id}</p>
            <p>{user.githubId}</p>
            <p>{user.githubUsername}</p>
            <img src={user.avatarUrl} alt="Your GitHub account's profile picture"/>
            <p>{user.totalPoints}</p>
            <p>{user.createdAt}</p>
        </>
    )
}