import "../styles/UserProfile.css";

export default function Statistics({user}) {
    return (
        <>
            <p>{user.createdAt}</p>
        </>
    )
}