# CommitQuest
CommitQuest is a web app that gamifies your GitHub activity contribution by awarding points for making commits, in addition it provides charts and statistics to help visualise your GitHub activity, with the goal of promoting productivity and consistent engagement in programming. 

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
