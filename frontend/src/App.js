import React from "react";
import {BrowserRouter, Route, Routes} from "react-router-dom";
import Dashboard from "./components/pages/Dashboard";
import Home from "./components/pages/Home";
import Information from "./components/pages/Information";
import Leaderboard from "./components/pages/Leaderboard";
import './styles/App.css';
import Profile from "./components/pages/Profile";
import CommitLog from "./components/pages/CommitLog";

function App() {
    return (
        <div className="App">
            <BrowserRouter>
                <Routes>
                    <Route path="/" element={<Home/>}/>
                    <Route path="/dashboard" element={<Dashboard/>}/>
                    <Route path="/information" element={<Information/>}/>
                    <Route path="/leaderboard" element={<Leaderboard/>}/>
                    <Route path="/profile" element={<Profile/>}/>
                    <Route path="/commit-log" element={<CommitLog/>}/>
                </Routes>
            </BrowserRouter>
        </div>
    );
}

export default App;
