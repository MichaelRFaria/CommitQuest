import React from "react";
import {BrowserRouter, Route, Routes} from "react-router-dom";
import Dashboard from "./components/main/Dashboard";
import Home from "./components/main/Home";
import Information from "./components/main/Information";
import Leaderboard from "./components/main/Leaderboard";
import './styles/App.css';
import Profile from "./components/main/Profile";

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
                </Routes>
            </BrowserRouter>
        </div>
    );
}

export default App;
