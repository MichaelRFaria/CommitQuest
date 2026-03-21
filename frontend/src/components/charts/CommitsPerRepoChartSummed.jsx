import {Pie, PieChart, ResponsiveContainer, Tooltip} from "recharts";

export default function CommitsPerRepoChartSummed({commitsPerRepoSummed}) {
    return (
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
                    data={commitsPerRepoSummed}
                    nameKey="repo"
                    dataKey="commits"
                    fill="#526791"
                    label

                />
                <Tooltip/>
            </PieChart>
        </ResponsiveContainer>
    )
}