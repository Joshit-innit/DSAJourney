class Solution {
    public int prices[];
    public int dp[][][];
    public int find (int index, int buy, int cap) {
        if (cap == 0) {
            return 0;
        }
        if (index == prices.length) {
            return 0;
        }

        if (dp[index][buy][cap] != -1) {
            return dp[index][buy][cap];
        }
        int profit = 0;
        if (buy == 1) {
            profit = Math.max(
                -prices[index] + find (index + 1, 0, cap),
                find (index + 1, 1, cap)
            );
        }
        else {
            profit = Math.max(
                prices[index] + find(index + 1, 1, cap - 1),
                find (index +1, 0, cap)
            );
        }
        return dp[index][buy][cap] = profit;
    }
    public int maxProfit(int[] prices) {
        this.prices = prices;
        int n = prices.length;
        dp = new int[n][2][3];
        for (int mat[][] : dp) {
            for (int rows[] : mat) {
                Arrays.fill(rows, -1);
            }
        }
        return find (0, 1, 2);

    }
}