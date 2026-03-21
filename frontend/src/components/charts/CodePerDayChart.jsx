import {CartesianGrid, Legend, Line, LineChart, ResponsiveContainer, Tooltip, XAxis, YAxis} from "recharts";

export default function CodePerDayChart({codePerDay}) {
    return (
        <ResponsiveContainer>
            <LineChart
                responsive
                data={codePerDay}
                margin={{
                    top: 0,
                    right: 20,
                    left: 20,
                    bottom: 0,
                }}
            >
                <Line type="monotone" dataKey="additions" name="Additions" stroke="#238636" activeDot={{r: 8}}/>
                <Line type="monotone" dataKey="deletions" name="Deletions" stroke="#a62828" activeDot={{r: 8}}/>
                <CartesianGrid strokeDasharray="3 3"/>
                <XAxis dataKey="date"/>
                <YAxis width="auto"/>
                <Tooltip/>
                <Legend/>
            </LineChart>
        </ResponsiveContainer>
    )
}