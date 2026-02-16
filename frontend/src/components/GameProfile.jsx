import "../styles/UserProfile.css";

export default function GameProfile({user}) {
    return (
        <>
            <p>{user.createdAt}</p>
        </>
    )
}