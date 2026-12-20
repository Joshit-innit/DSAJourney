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
            Arrays.fill(row, 0);
        }
        int prev[] = new int[amount + 1];
        int current[] = new int[amount + 1];
        for (int t = 0; t <= amount; t++) {
            prev[t] = (t % coins[0] == 0) ? t / coins[0] : 1_000_000_000;  
        }
        for (int index = 1; index < n; index++) {
            for (int t = 0; t <= amount; t++) {
                
                int nottake = prev[t];
                int take = 1_000_000_000;
                if (coins[index] <= t) {
                    take = 1 + current[t - coins[index]];
                }

                current[t] = Math.min(take, nottake);
            }
            prev = current;
        }
        int result = prev[amount];
        return result >= 1_000_000_000 ? -1 : result;
        
    }
}