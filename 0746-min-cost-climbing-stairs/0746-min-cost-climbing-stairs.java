class Solution {
    public int dp[];
    public int find(int index, int cost[]) {
        if (index == 0) {
            return cost[0];
        }
        if (index == 1) {
            return cost[1];
        }
        if (dp[index] != -1) {
            return dp[index];
        }
        int oneStepBack = find (index - 1, cost);
        int twoStepBack = find (index - 2, cost);
        return dp[index] = cost[index] + Math.min(oneStepBack, twoStepBack);
    }
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        dp = new int[n];
        Arrays.fill(dp, -1);
        return Math.min(find(n - 1, cost), find (n - 2, cost));
    }
}