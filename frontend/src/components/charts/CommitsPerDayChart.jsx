import {Bar, BarChart, CartesianGrid, Legend, ResponsiveContainer, Tooltip, XAxis, YAxis} from "recharts";

export default function CommitsPerDayChart({commitsPerDay}) {
    return (
        <ResponsiveContainer>
            <BarChart
                responsive
                data={commitsPerDay}
                margin={{
                    top: 0,
                    right: 20,
                    left: 20,
                    bottom: 0,
                }}
            >
                <CartesianGrid  strokeDasharray="3 3"/>
                <XAxis dataKey="date" angle={-45} height={40} interval={1} tickMargin={15}/>
                <YAxis width="auto"/>
                <Tooltip labelStyle={{color: '#526791', fontWeight: 'bold', textDecoration: '1px underline'}}/>
                <Legend/>
                <Bar dataKey="commits" name="Commits" fill="#526791"/>
            </BarChart>
        </ResponsiveContainer>
    )
}