import {Pie, PieChart, ResponsiveContainer, Tooltip} from "recharts";

// ReChart's chart showing number of commits per repo in a given timeframe (today/this week/this month)
export default function CommitsPerRepoChartTruncated({commitsPerRepoTruncated, commitsPerRepoTruncatedTimeframe}) {
    return (
        <>
            {/* Pie charts are invisible if given empty data (unlike bar charts) so we check if there is data to be displayed,
             if there is then we display the pie chart, otherwise we display an appropriate mess */}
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
                    <p>No commits made {commitsPerRepoTruncatedTimeframe.toLowerCase().substring(0, commitsPerRepoTruncatedTimeframe.length - 2)}!</p> {/* formatting timeframe to be grammatically correct for this sentence */}
                    <p>Try changing the statistics timeframe or making some commits to view this pie chart!</p>
                </div>
            )}
        </>
    )
}