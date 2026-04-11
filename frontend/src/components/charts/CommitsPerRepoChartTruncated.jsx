import {Pie, PieChart, ResponsiveContainer, Tooltip} from "recharts";

export default function CommitsPerRepoChartTruncated({commitsPerRepoTruncated, commitsPerRepoTruncatedTimeframe}) {
    return (
        <>
            {(commitsPerRepoTruncated.length > 0) ? (
                <ResponsiveContainer>
                    <PieChart
                        margin={{
                            top: 0,
                            right: 0,
                            left: 0,
                            bottom: 50,
                        }}
                        responsive
                    >
                        <Pie
                            data={commitsPerRepoTruncated}
                            nameKey="repo"
                            dataKey="commits"
                            fill="#526791"
                            label
                        />
                        <Tooltip labelStyle={{color: '#526791', fontWeight: 'bold', textDecoration: '1px underline'}}/>
                    </PieChart>
                </ResponsiveContainer>
            ) : (
                <div style={{
                    width: '100%',
                    display: 'flex',
                    alignItems: 'center',
                    justifyContent: 'center',
                    flexDirection: 'column'
                }}>
                    <p>No commits made {commitsPerRepoTruncatedTimeframe.toLowerCase().substring(0, commitsPerRepoTruncatedTimeframe.length - 2)}!</p> {/* lowercase for grammar and removing "'s" */}
                    <p>Try changing the statistics timeframe or making some commits to view this pie chart!</p>
                </div>
            )}
        </>
    )
}