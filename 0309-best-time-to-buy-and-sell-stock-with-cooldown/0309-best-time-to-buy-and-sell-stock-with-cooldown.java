class Solution {
    public int dp[][];
    public int prices[];
    public int find (int index, int buy) {
        if (index >= prices.length) {
            return 0;
        }
        if (dp[index][buy] != Integer.MIN_VALUE) {
            return dp[index][buy];
        }
        int profit = 0;
        if (buy == 1) {
            profit = Math.max(
                -prices[index] + find (index + 1, 0),
                0 + find (index + 1, 1)
            );
        }
        else {
            profit = Math.max(
                prices[index] + find (index + 2, 1),
                0 + find (index + 1, 0)
            );
        }
        return dp[index][buy] = profit;
    }
    public int maxProfit(int[] prices) {
        this.prices = prices;
        dp = new int[prices.length + 1][2];
        for (int rows[] : dp) {
            Arrays.fill(rows, Integer.MIN_VALUE);
        }
        return find (0, 1);
    }
}