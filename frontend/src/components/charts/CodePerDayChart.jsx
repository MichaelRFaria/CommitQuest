import {CartesianGrid, Legend, Line, LineChart, ResponsiveContainer, Tooltip, XAxis, YAxis} from "recharts";

// ReChart's chart showing code changes in a given timeframe
export default function CodePerDayChart({codePerDay}) {
    return (
        <ResponsiveContainer>
            <LineChart
                responsive
                data={codePerDay}
                margin={{
                    top: 0,
                    right: 0,
                    left: 0,
                    bottom: 50,
                }}
            >
                <Line type="monotone" dataKey="additions" name="Additions" stroke="#238636" activeDot={{r: 8}}/>
                <Line type="monotone" dataKey="deletions" name="Deletions" stroke="#a62828" activeDot={{r: 8}}/>
                <CartesianGrid strokeDasharray="3 3"/>
                <XAxis dataKey="date" angle={-45} height={40} interval={1} tickMargin={15}/>
                <YAxis width="auto"/>
                <Tooltip labelStyle={{color: '#526791', fontWeight: 'bold', textDecoration: '1px underline'}}/>
                <Legend verticalAlign={"bottom"} height={5}/>
            </LineChart>
        </ResponsiveContainer>
    )
}