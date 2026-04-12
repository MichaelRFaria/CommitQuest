import "../../styles/Information.css"
import {useNavigate} from "react-router-dom";

// information page
export default function Information() {
    const navigate = useNavigate();

    return (
        <div id="informationContainer">
            <div id="informationNavbar">
                <ul>
                    {/* these bookmarks point to span tags above the headings to ensure the headings aren't hidden by the navbar which is uses fixed CSS positioning */}
                    <li><a href="#overview">Overview</a></li>
                    <li><a href="#the-story">The Story</a></li>
                    <li><a href="#features">Features</a></li>
                    <li><a href="#how-it-works">How it works</a></li>
                    <li><a href="#points-and-levelling">Points and Levelling</a></li>
                    <li><a href="#privacy-and-data-usage">Privacy and Data</a></li>
                    <li><a href="#disclaimers">Disclaimers</a></li>
                    <li><a href="#the-future">The Future</a></li>
                    <li><a onClick={() => navigate("/")}>Home</a></li>
                </ul>
            </div>
            <div>
                <span id="overview"></span>
                <h1>Overview</h1>
                <p>CommitQuest is a tool that connects to your GitHub account and turns your coding activity into a
                    progression system. By tracking commits across your repositories, CommitQuest awards you points,
                    levels and streaks to help visualise and motivate consistent development.</p>
            </div>
            <div>
                <span id="the-story"></span>
                <h1>CommitQuest's Story</h1>
                <p>Going into my final year of university, I wanted to strengthen my programming portfolio, so I set
                    myself a simple goal: make at least one GitHub commit every day. The idea was that small, consistent
                    contributions would build up over time into meaningful projects, while also helping me regain my
                    coding momentum after a summer of not programming.</p>
                <p>As I stuck with it, I found a new sense of
                    motivation. Maintaining a streak became surprisingly important to me, and GitHub's activity heatmap
                    made my progress feel tangible. Watching my GitHub profile's contribution chart slowly fill with
                    green squares gave a real sense
                    of satisfaction and made consistency feel rewarding.</p>
                <p>Nearly seven months later, I had made over
                    500 contributions across multiple projects, significantly improving both my skills and discipline.
                    This experience made me realise how powerful simple systems like streaks and visual progress can be;
                    not just for coding, but for building habits in general.<br/>This idea became the foundation for
                    CommitQuest. I wanted to take the motivation I felt and expand it into a more engaging, game-like
                    experience. Something that tracks progress, rewards consistency, and makes development feel more
                    interactive. I've since started applying similar ideas to other areas of my life, including reading
                    manga and classic literature, to build consistency across my hobbies.</p>
            </div>
            <div>
                <span id="features"></span>
                <h1>Features</h1>
                <p>CommitQuest contains the following capabilities:</p>
                <ul>
                    <li>GitHub OAuth login</li>
                    <li>Automatic GitHub repository and commit synchronisation</li>
                    <li>Points and levelling system</li>
                    <li>User leaderboard ranking system</li>
                    <li>Activity visualisations and analytics</li>
                    <li>Streak tracking</li>
                </ul>
            </div>
            <div>
                <span id="how-it-works"></span>
                <h1>How it works</h1>
                <p>CommitQuest is quite simple!</p>
                <ol>
                    <li>Log in with GitHub</li>
                    <li>CommitQuest automatically retrieves information about your repositories and commits</li>
                    <li>Commits are automatically synchronized and analysed</li>
                    <li>Points are calculated for each commit</li>
                    <li>Your progress appears on the dashboard</li>
                </ol>
            </div>
            <div id="pointsAndLevellingInfo">
                <span id="points-and-levelling"></span>
                <h1 id="points-and-levelling">The points and levelling system</h1>
                <p>A lot of thought has been put into crafting CommitQuest's points and levelling system.</p>
                <h3>Points</h3>
                <p>CommitQuest awards your GitHub commits with points, based on the following factors:</p>
                <h4>Base</h4>
                <ul>
                    <li>A base amount of points are given to every commit.</li>
                    <p>This ensures that every commit is rewarded with at least some points.<br/>(10 base points per
                        commit).</p>
                    <li>A bonus amount of points are given for the number of lines of code added and deleted.</li>
                    <p>Additions grant more points than deletions, encouraging commits that implement features, while
                        also rewarding refactoring, generalisation and code cleaning.<br/>(3 points per addition, 1
                        point per deletion).</p>
                </ul>
                <h4>Multipliers</h4>
                <ul>
                    <li>Points awarded from the number of lines of code scale against the square root.</li>
                    <p>This helps encourage moderately sized commits, while still rewarding larger commits.</p>
                    <li>A bonus multiplier is applied to your first few commits made per day.</li>
                    <p>This discourages spamming commits by giving diminishing returns on points, while still rewarding
                        points to commits made beyond the limit.<br/>(1.2x points for first 3 commits, 1.1x points for
                        next 5 commits, then 1.0x points for any additional commits).</p>
                    <li>A scaling factor greater than 1 is applied based on your daily commit streak.</li>
                    <p>This encourages daily engagement and consistency.<br/>(1.1x points for a 3+ day streak, 1.25x
                        points for a 7+ day streak, 1.5x points for a 14+ day streak)</p>
                </ul>
                <h3>Levelling</h3>
                <p>The levelling system is quite simple!</p>
                <ul>
                    <li>Your level is based on your overall account points.</li>
                    <p>Your overall account points are the sum of all the points awarded from all of your commits.</p>
                    <li>Level requirements increase quadratically.</li>
                    {/*maybe exponentially?*/}
                    <p>This provides a levelling curve, where initially it is easier to level up, but requires more
                        effort later on.</p>
                </ul>
                <h3>Additional points:</h3>
                <ul>
                    <li>Commits made prior to your CommitQuest account registration will receive scores, but will not
                        contribute to your overall account level.
                    </li>
                    <p>This allows prior commits to be visualised while ensuring you start at level 1, the start of your
                        journey!</p>
                    <li>Points awarded from the number of lines of code above 500, give diminishing returns.</li>
                    <p>This prevents commits such as project initialisations with auto-generated code (often thousands
                        or tens
                        of thousands of lines long) from granting huge amounts of points, misrepresenting progress and
                        graphs.</p>
                </ul>
                <p>Overall, the points and levelling system were made, trying to ensure: every commit is rewarded, more
                    effort provides more reward, spam is discouraged, mega length commits are discouraged, consistency
                    is promoted, and stress is kept to a
                    minimal (streak multiplier doesn't massively affect scores, so don't worry if you break your
                    streak!).</p>
            </div>
            <div id="privacyAndDataInfo">
                <span id="privacy-and-data-usage"></span>
                <h1>Privacy and Data Usage</h1>
                <p>CommitQuest utilises OAuth 2.0, an authorisation protocol that allows CommitQuest to get limited
                    access to your GitHub account without requiring any of your login credentials.</p>
                <a href="https://oauth.net/about/introduction/">Learn more about OAuth here</a>
                <h3>What CommitQuest requests</h3>
                <p>CommitQuest will only request two permissions to your GitHub account:</p>
                <ol>
                    <li>Read all user profile data</li>
                    <p>Grants access to read your GitHub profile data.</p>
                    <li>Access to private repositories (optional)</li>
                    <p>You can optionally grant CommitQuest access to your private repositories in order to include them
                        in your analytics.<br/>This uses GitHub's "repo" scope, labelled as "Full control of private
                        repositories."<br/>You should know that while this permission technically allows a wide range of
                        actions, CommitQuest will <strong>only</strong> use it to read private repository metadata and
                        metadata of commits stored in private repositories.
                        CommitQuest will <strong>never</strong> create, modify or delete any of your repositories or
                        code.<br/>Finally, CommitQuest will repeat this information before you grant this permission.
                    </p>
                    <a href="https://docs.github.com/en/apps/oauth-apps/building-oauth-apps/scopes-for-oauth-apps#available-scopes">Learn
                        more about GitHub OAuth scopes here (see "read:user" and "repo" scope)</a>
                </ol>
                <p>You remain in full control of your data. At any time you can revoke CommitQuest's permissions to your
                    account, via your GitHub account settings (or via this <a
                        href="https://github.com/settings/connections/applications/Ov23li7Vx86kyTsFDhpz">link which can
                        also be found on the home page</a>). Additionally, you can choose to delete your account from
                    the dashboard at any time.</p>
                <h3>What CommitQuest accesses</h3>
                <p>CommitQuest will access the following:</p>
                <ul>
                    <li>Public account information</li>
                    <li>Repository information (only public repositories unless you grant access to private
                        repositories)
                    </li>
                    <li>Commit information (only made to public repositories unless you grant access to private
                        repositories)
                    </li>
                </ul>
                <h3>What CommitQuest stores</h3>
                <p>CommitQuest will store the following information in its database:</p>
                <ul>
                    <li>Your GitHub account ID, username and avatar URL</li>
                    <li>Your repositories' metadata (such as name, owner and date of creation)</li>
                    <li>Your commits' metadata (such as commit ID, number of lines of code added and deleted, and date
                        of creation)
                    </li>
                    <li>Calculated values such as points and streaks</li>
                </ul>
                <p>This data is used to generate analytics, track progress over time, and display your activity within
                    the application.</p>
                <h4>What CommitQuest does not store or access</h4>
                <p>CommitQuest will <strong>NOT</strong> store or access the following information:</p>
                <ul>
                    <li>Account login credentials (such as your password)</li>
                    <p>Authentication is handled securely via GitHub's OAuth system.</p>
                    <li>Code contents</li>
                </ul>
                <p>Additionally, CommitQuest will never perform any actions on your account or repositories, such as
                    creating, modifying or deleting content. All access is read-only and used solely for analysis and
                    visualisation.</p>
            </div>
            <div>
                <span id="disclaimers"></span>
                <h1>Disclaimers</h1>
                <p>Some additional points to note:</p>
                <ul>
                    <li>Commits must be synchronised with CommitQuest and may not show on your dashboard immediately,
                        you can either:
                        refresh the dashboard page or select the "Sync GitHub data" from the options section
                        (additionally CommitQuest automatically synchronises your repositories and commits at set
                        intervals).
                    </li>
                    <li>Streaks are calculated based on CommitQuest's data on your commits, this means that you must not
                        only make a GitHub commit daily, but you must also synchronise this commit with CommitQuest
                        daily, in
                        order for this streak to be reflected in CommitQuest.
                    </li>
                    <li>For database consistency and streak logic purposes, following account creation, your streak and
                        last
                        commit date will appear as the day before your account creation. This will correct itself as
                        soon as you synchronise your first scoring commit.
                    </li>
                    <li>Charts show 31 days, 16 weeks and 12 months for daily, weekly and monthly timeframes
                        respectively.
                    </li>
                </ul>
            </div>
            <div>
                <span id="the-future"></span>
                <h1>The Future</h1>
                <p>In the future, CommitQuest will implement:</p>
                <ul>
                    <li>Email and browser notifications system</li>
                    <li>Goal management system</li>
                    <li>Achievement system</li>
                </ul>
            </div>
        </div>
    )
}