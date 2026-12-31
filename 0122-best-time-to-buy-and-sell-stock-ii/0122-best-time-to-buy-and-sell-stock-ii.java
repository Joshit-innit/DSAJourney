class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int dp[][] = new int[n + 1][2];
        int prev[] = new int[n + 1];

        for (int index = n - 1; index >= 0; index--) {
            for (int buy = 0; buy <= 1; buy++) {
                int profit = 0;
                if (buy == 1) {
                    profit = Math.max(
                        -prices[index] + prev[0],
                        prev[1]
                    );
                }else {
                    profit = Math.max(
                        prices[index] + prev[1],
                        prev[0]
                    );
                }
                prev[buy] = profit;
            }
        }
        return prev[1];
    }
}