import {Pie, PieChart, ResponsiveContainer, Tooltip} from "recharts";

export default function CommitsPerRepoChart({commitsPerRepo}) {
    return (
        <ResponsiveContainer>
            <PieChart
                responsive
            >
                <Pie
                    data={commitsPerRepo}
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