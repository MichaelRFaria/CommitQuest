# CommitQuest
CommitQuest is a web app that gamifies your GitHub activity contribution by awarding points for making commits, in addition it provides charts and statistics to help visualise your GitHub activity, with the goal of promoting productivity and consistent engagement in programming.

Created as part of my "Individual Project" university module. I recieved 73 out of 100 marks on this coursework.

## Features
- **GitHub OAuth Authentication** – Securely authenticate using your GitHub account.
- **GitHub Integration** – Retrieve repository and commit data directly from the GitHub API.
- **Private Repository Support** – Optionally grant access to private repositories to include them in your statistics.
- **Gamified Points System** – Earn points for commits and code additions, with a bonus system to reward consistent activity.
- **Streak Tracking** – Track consecutive days of coding activity, including current and longest streaks.
- **User Levels** – Progress through levels based on accumulated points.
- **Interactive Analytics Dashboard** – Visualise GitHub activity through interactive charts, including:
  - Commits per repository.
  - Commits per day.
  - Points earned over time.
  - Code additions and deletions over time.
- **Customisable Statistics** – View activity across daily, weekly and monthly timeframes, with the ability to navigate between periods.
- **Scoring Filters** – Toggle between all recorded commits and commits eligible for points.
- **Leaderboard** – Compare total points and rankings against other CommitQuest users.
- **User Profiles** – View user statistics, GitHub information and contribution activity.
- **Commit History** – Browse recorded commits and their associated statistics and points.
- **Account Management** – Manually synchronise GitHub data, reset account statistics and delete your account.
- **Responsive Automatic Data Synchronisation** – Automatically retrieves repository and commit information from GitHub and updates the dashboard with the latest available data.

## Gallery
<p align="center">
 <img width="640" height="360" alt="home" src="https://github.com/user-attachments/assets/839bf05c-6f96-4e4c-ba21-703b8ac568e6" />
 <br>
 <em>Home page</em>
</p>
<hr/>
<p align="center">
 <img width="640" height="360" alt="dashboard" src="https://github.com/user-attachments/assets/2103d59b-acd8-4ef7-93ec-adf87eb46d88" />
 <br>
 <em>Dashboard page</em>
</p>
<hr/>
<p align="center">
 <img width="640" height="360" alt="profile" src="https://github.com/user-attachments/assets/5891dc21-2290-4b86-83a6-44b55e8e80ab" />
 <br>
 <em>Profile page</em>
</p>
<hr/>
<p align="center">
 <img width="640" height="360" alt="information" src="https://github.com/user-attachments/assets/1aa61b77-d99f-4a05-96c9-9688a6773343" />
 <br>
 <em>Information page</em>
</p>
<hr/>
<p align="center">
 <img width="640" height="360" alt="commit-log" src="https://github.com/user-attachments/assets/343402ab-0d56-4dc0-9694-6bc44aceabff" />
 <br>
 <em>Commit log page</em>
</p>
<hr/>
<p align="center">
 <img width="640" height="360" alt="leaderboard" src="https://github.com/user-attachments/assets/e46ad1da-41ff-4072-987c-5e0d82d3c1cc" />
 <br>
 <em>Leaderboard Page</em>
</p>


## Folder structure
 - `\backend\` - Spring Boot application (backend)
   - `\backend\src\main\java\com\michaelf\commitquest\` is where you will find the majority of the backend logic (Java class files)
   - `\backend\src\main\resources\application.properties` is where you will need to find the environment variables (see Environment Variables section)
 - `\frontend\` - React application (frontend)
   - `\frontend\src\` is where you will find pages, components and styling 
   - `\frontend\public\` and `\frontend\public\assets` is where you will find assets used in the frontend
 - `db.sql` - SQL scripts for sample database data
 - `README.md` - information and instructions to run the app

## Requirements
 - Java 17+
 - Node.js 20.17.0+
 - PostgreSQL 18+
 - A GitHub account
 - A configured GitHub OAuth app

## Database setup
1. Create a PostgreSQL database called `commit_quest_db`
2. Create a PostgreSQL database user called `commitquest_user`
3. Set a password for the user (used in environment variables)
4. Tables will be auto-generated via Hibernate when you run the backend
5. Optional: load sample data using `psql -U commitquest_user -d commit_quest_db -f db.sql` (The application will function without the sample data, but this provides better data for the leaderboard and profile pages.)

## Backend setup
(Environment variables must be set before running the backend see Environment Variables section)

1. Configure application.properties located at `\backend\src\main\resources\application.properties`
2. Navigate to the `backend` directory
3. Run using: `./mvnw spring-boot:run`

(Backend runs on: http://localhost:8080)

## Frontend setup
1. Navigate to the `frontend` directory
2. Run using: `npm install`, once installation is complete, run `npm start`

(Frontend runs on: http://localhost:3000)

## Environment variables
You must set up the following environment variables, alternatively you can replace the envs in the `\backend\src\main\resources\application.properties` file with the appropriate values.

DB_PASSWORD=your_db_user_password
GITHUB_CLIENT_ID=your_oauth_app_client_id
GITHUB_CLIENT_SECRET=your_oauth_app_client_secret

## GitHub OAuth Setup
1. Go to https://github.com/settings/developers
2. Create a new OAuth App
3. Set:
    - Homepage URL: http://localhost:3000
    - Callback URL: http://localhost:8080/login/oauth2/code/
4. Copy Client ID and Client Secret into environment variables

### Final notes
 - The frontend styling has been designed for Firefox, however due to some CSS styling, on other browsers any progress bars (seen in the notification element and the game profile section) may not be styled correctly, however this does not hinder your experience.
