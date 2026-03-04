import {Pie, PieChart, ResponsiveContainer, Tooltip} from "recharts";

export default function CommitsPerRepoChartSummed({commitsPerRepoSummed}) {
    return (
        <ResponsiveContainer>
            <PieChart
                responsive
            >
                <Pie
                    data={commitsPerRepoSummed}
                    nameKey="repo"
                    dataKey="commits"
                    fill="#8352df"
                    label
                />
                <Tooltip/>
            </PieChart>
        </ResponsiveContainer>
    )
}