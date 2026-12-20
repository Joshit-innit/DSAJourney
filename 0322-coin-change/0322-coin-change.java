class Solution {
    public int coins[];
    public int dp[][];
    public int find (int index, int target) {
        if (index == 0) {
            if (target % coins[0] != 0) {
                return 1_000_000_000;
            }
            return target / coins[0];
        }
        if (dp[index][target] != -1) {
            return dp[index][target];
        }
        int notpick = find (index - 1, target);
        int pick = 1_000_000_000;
        if (coins[index] <= target) {
            pick = 1 + find (index, target - coins[index]);
        }
        return dp[index][target] = Math.min(pick, notpick);
    }
    public int coinChange(int[] coins, int amount) {
        this.coins = coins;
        int n = coins.length;
        dp = new int[n][amount + 1];
        for (int row[] : dp) {
            Arrays.fill(row, -1);
        }
        int result = find (n - 1, amount);
        return result >= 1_000_000_000 ? -1 : result;
    }
}