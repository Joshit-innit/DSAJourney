class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int minimumVal = prices[0];
        for (int i = 1; i < prices.length; i++) {
            int profitGenerated = prices[i] - minimumVal;
            maxProfit = Math.max(profitGenerated, maxProfit);
            minimumVal = Math.min(minimumVal, prices[i]);
        }
        return maxProfit;
    }
}