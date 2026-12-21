class Solution {
    public int coins[];
    public int dp[][];
    public int find (int index, int target) {
        if (index == 0) {
            return (target % coins[0] == 0) ? 1 : 0;
        }

        if (dp[index][target] != -1) {
            return dp[index][target];
        }
        int nottake = find (index - 1, target);
        int take = 0;
        if (coins[index] <= target) {
            take = find (index, target - coins[index]);
        }
        return dp[index][target] = take + nottake;
    }
    public int change(int target, int[] coins) {

        int n = coins.length;
        this.dp = new int[n][target + 1];
        for (int rows[] : dp) {
            Arrays.fill(rows, -1);
        }
        for (int t = 0; t <= target; t++) {
            dp[0][t] = (t % coins[0] == 0) ? 1 : 0;
        } 

        for (int index = 1; index < n; index++) {
            for (int t = 0; t <= target; t++) {
                int notpick = dp[index - 1][t];
                int pick = 0;
                if (coins[index] <= t) {
                    pick = dp[index][t - coins[index]];
                }
                dp[index][t] = pick + notpick;
            }
        }

        return dp[n - 1][target];
    }
}