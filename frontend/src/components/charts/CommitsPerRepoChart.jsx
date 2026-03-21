import {Pie, PieChart, ResponsiveContainer, Tooltip} from "recharts";

export default function CommitsPerRepoChart({commitsPerRepo}) {
    return (
        <>
            {(commitsPerRepo.length > 0) ? (
                <ResponsiveContainer>
                    <PieChart
                        margin={{
                            top: 0,
                            right: 20,
                            left: 20,
                            bottom: 0,
                        }}
                        responsive
                    >
                        <Pie
                            data={commitsPerRepo}
                            nameKey="repo"
                            dataKey="commits"
                            fill="#526791"
                            label
                        />
                        <Tooltip/>
                    </PieChart>
                </ResponsiveContainer>
            ) : (
                <div style={{width: '100%', display: 'flex', alignItems: 'center', justifyContent: 'center', flexDirection: 'column'}}>
                    <p>No commits made this day/week/month!</p>
                    <p>Try changing the statistics timeframe or making some commits to view this pie chart!</p>
                </div>
            )}
        </>
    )
}