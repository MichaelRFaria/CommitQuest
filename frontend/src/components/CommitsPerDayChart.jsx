import {Bar, BarChart, CartesianGrid, Legend, ResponsiveContainer, Tooltip, XAxis, YAxis} from "recharts";

export default function CommitsPerDayChart({commitsPerDay}) {
    return (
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
    )
}