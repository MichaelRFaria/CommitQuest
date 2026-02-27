import {
    BarChart,
    Bar,
    CartesianGrid,
    XAxis,
    YAxis,
    Tooltip,
    Legend,
    ResponsiveContainer,
    PieChart,
    Pie, LineChart, Line
} from 'recharts';
import "../styles/UserProfile.css";
import {useEffect, useState} from "react";
import {getCommitsPerDay, getCommitsPerRepo, getCurrentUser, getPointsPerDay} from "../api/api";

// ReChart graphs should use inline styling to prevent issues rendering (DOM?)
export default function Statistics({user}) {
    const [commitsPerDay, setCommitsPerDay] = useState([]);
    const [commitsPerRepo, setCommitsPerRepo] = useState([]);
    const [pointsPerDay, setPointsPerDay] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        getCommitsPerDay().then(commitsPerDay => {
            setCommitsPerDay(commitsPerDay);
            //console.log(commitsPerDay)
        })
        getCommitsPerRepo().then(commitsPerRepo => {
            setCommitsPerRepo(commitsPerRepo);
            //console.log(commitsPerRepo)
        })
        getPointsPerDay().then(pointsPerDay => {
            setPointsPerDay(pointsPerDay);
            console.log(pointsPerDay)
        })

        setLoading(false);

    }, []);

    if (loading) {
        return <p>Loading</p>
    }

    return (
        <div style={{width: '100%', height: 300, display: 'flex'}}>
            <ResponsiveContainer>
                <BarChart
                    responsive
                    data={commitsPerDay}
                    margin={{
                        top: 10,
                        right: 10,
                        left: 0,
                        bottom: 0,
                    }}
                >
                    <CartesianGrid strokeDasharray="3 3"/>
                    <XAxis dataKey="date"/>
                    <YAxis width="auto"/>
                    <Tooltip/>
                    <Legend/>
                    <Bar dataKey="commits" name="Commits" fill="#8352df"/>
                </BarChart>
            </ResponsiveContainer>

            <ResponsiveContainer>
                <PieChart
                    responsive
                >
                    <Pie
                        data={commitsPerRepo}
                        nameKey="repo"
                        dataKey="commits"
                        fill="#8352df"
                        label
                    />
                    <Tooltip/>
                </PieChart>
            </ResponsiveContainer>

            <ResponsiveContainer>
                <LineChart
                    responsive
                    data={pointsPerDay}
                    margin={{
                        top: 10,
                        right: 10,
                        left: 0,
                        bottom: 0,
                    }}
                >
                    <Line type="monotone" dataKey="points" name="Points" stroke="#8352df" activeDot={{r: 8}}/>
                    <CartesianGrid strokeDasharray="3 3"/>
                    <XAxis dataKey="date"/>
                    <YAxis width="auto"/>
                    <Tooltip/>
                    <Legend/>
                </LineChart>
            </ResponsiveContainer>
        </div>
    )
}