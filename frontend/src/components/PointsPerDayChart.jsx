import {CartesianGrid, Legend, Line, LineChart, ResponsiveContainer, Tooltip, XAxis, YAxis} from "recharts";

export default function PointsPerDayChart({pointsPerDay}) {
    return (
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
    )
}