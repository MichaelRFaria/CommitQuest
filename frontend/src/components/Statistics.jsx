import {BarChart, Bar, CartesianGrid, XAxis, YAxis, Tooltip, Legend, ResponsiveContainer} from 'recharts';
import "../styles/UserProfile.css";

// ReChart graphs should use inline styling to prevent issues rendering (DOM?)
export default function Statistics({user}) {
    const data = [{date: "2026-01-01", commits: 1}, {date: "2026-01-02", commits: 2}]

    return (
        <div style={{width: '100%', height: 300}}>
            <ResponsiveContainer>
                <BarChart
                    responsive
                    data={data}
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
        </div>
    )
}