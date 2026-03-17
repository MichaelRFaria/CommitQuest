import {useNavigate} from "react-router-dom";
import "../../styles/Information.css"

export default function Information() {
    const navigate = useNavigate();

    //todo add link or similar back to home page
    return (
        <div id="informationContainer">
            <div>
                <h1>Overview</h1>
                <p>CommitQuest is a tool that connects to your GitHub account and turns your coding activity into a
                    progression system. By tracking commits across your repositories, CommitQuest awards you points,
                    levels and streaks to help visualise and motivate consistent development.</p>
            </div>
            <div>
                <h1>CommitQuest's Story</h1>
                <p>Going into my final year of university, I wanted to strengthen my programming portfolio, so I set
                    myself a simple goal: make at least one GitHub commit every day. The idea was that small, consistent
                    contributions would build up over time into meaningful projects, while also helping me regain my
                    coding momentum after a summer of not programming.<br/>As I stuck with it, I found a new sense of
                    motivation. Maintaining a streak became surprisingly important to me, and GitHub's activity heatmap
                    made my progress feel tangible. Watching my profile slowly fill with green squares gave a real sense
                    of satisfaction and made consistency feel rewarding.<br/>Nearly seven months later, I had made over
                    500 contributions across multiple projects, significantly improving both my skills and discipline.
                    This experience made me realise how powerful simple systems like streaks and visual progress can be;
                    not just for coding, but for building habits in general.<br/>This idea became the foundation for
                    CommitQuest. I wanted to take the motivation I felt and expand it into a more engaging, game-like
                    experience. Something that tracks progress, rewards consistency, and makes development feel more
                    interactive. I've since started applying similar ideas to other areas of my life, including reading
                    manga and classic literature, to build consistency across my hobbies.</p>
            </div>
            <div>
                <h1>Features</h1>
                <p>CommitQuest contains the following capabilities:</p>
                <ul>
                    <li>GitHub OAuth login</li>
                    <li>Automatic GitHub repository and commit syncing</li>
                    <li>Points and leveling system</li>
                    <li>Activity charts and analytics</li>
                    <li>Streak tracking</li>
                </ul>
            </div>
            <div>
                <h1>How it works</h1>
                <p>CommitQuest is quite simple!</p>
                <ol>
                    <li>Log in with GitHub</li>
                    <li>CommitQuest automatically retrieves your repositories and their commits</li>
                    <li>Commits are automatically synced and analysed</li>
                    <li>Points are calculated for each commit</li>
                    <li>Your progress appears on the dashboard</li>
                </ol>
            </div>
            <div id="pointsAndLevelingInfo">
                <h1>The points and leveling system</h1>
                <p>A lot of thought has been put into crafting CommitQuest's points and leveling system.</p>
                <h3>Points</h3>
                <p>GitHub commits award you with points, based on the following factors:</p>
                <h4>Base</h4>
                <ul>
                    <li>A base amount of points are given to every commit.</li>
                    <p>This ensures that every commit is rewarded with at least some points.</p>
                    <li>A bonus amount of points are given for the number of lines of code added and deleted.</li>
                    <p>Additions grant more points than deletions, encouraging commits that implement features, while
                        also rewarding refactoring, generalisation and code cleaning.</p>
                </ul>
                <h4>Multipliers</h4>
                <ul>
                    <li>A scaling factor less than 1 is applied to commits made after a certain limit per day.</li>
                    <p>This discourages spamming commits by giving diminishing returns, while still granting some
                        points.</p>
                    <li>A scaling factor greater than 1 is applied based on your commit streak.</li>
                    <p>This encourages consistency.</p>
                </ul>
                <h3>Levelling</h3>
                <p>The levelling system is quite simple!</p>
                <ul>
                    <li>Your level is based on your overall account points.</li>
                    <p>Your overall account points are the sum of all the points from all your commits..</p>
                    <li>Level requirements increase quadratically.</li>
                    {/*maybe exponentially?*/}
                    <p>This provides a steady levelling curve, where initially it is easier to level up, requiring more
                        effort later on.</p>
                </ul>
                <h3>Additional points:</h3>
                <ul>
                    <li>Commits made prior to your CommitQuest account registration will receive scores, but will not
                        contribute to your overall account level.
                    </li>
                    <p>This allows prior commits to be visualised while ensuring you start at level 1, the start of your
                        journey!</p>
                    <li>Commits that are extremely large will not award any points.</li>
                    {/*todo actually implement this*/}
                    <p>This prevents scenarios such as project initialised auto-generated code (often thousands or tens
                        of thousands of lines long) from granting huge amounts of points, misrepresenting progress and
                        graphs.</p>
                </ul>
                <p>Overall, the points and leveling system were made, trying to ensure: every commit is rewarded, more
                    effort provides more reward, spam is discouraged, consistency is promoted, and stress is kept to a
                    minimal (streak multiplier doesn't massively affect scores, so don't worry if you break your
                    streak!).</p>
            </div>
            <div>
                <h1>Privacy and Data Usage</h1>
                <p>text</p>
            </div>
            <div>
                <h1>Disclaimers</h1>
                <p>text</p>
            </div>
            <div>
                <h1>The Future</h1>
                <p>TBA</p>
            </div>
        </div>
    )
}