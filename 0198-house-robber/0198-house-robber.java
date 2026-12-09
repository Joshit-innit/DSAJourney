class Solution {
    public int dp[];
    // Memoization technique
    // public int find (int nums[], int index) {
    //     if (index == 0) {
    //         return nums[index];
    //     }
    //     if (index < 0) {
    //         return 0;
    //     }
    //     if (dp[index] != -1) {
    //         return dp[index];
    //     }
    //     int pick = nums[index] + find (nums, index - 2);
    //     int notpick = find (nums, index - 1);
    //     return dp[index] = Math.max(pick, notpick);
    // }
    // public int rob(int[] nums) {
    //     int n = nums.length;
    //     dp = new int[n + 1];
    //     Arrays.fill(dp, -1);
    //     return find (nums, n - 1);
    // }
    //
    //Tabulation-Bottom-up
    // public int rob(int[] nums) {
    //     int n = nums.length;
    //     dp = new int[n + 1];
    //     Arrays.fill(dp, -1);
    //     dp[0] = nums[0];
    //     for (int i = 1; i < n; i++) {
    //         int pick = nums[i]; if (i > 1) pick += dp[i - 2];
    //         int notpick = dp[i - 1];
    //         dp[i] = Math.max(pick, notpick);
    //     }
    //     return dp[n - 1];
    // }
    //
    // Space Optimized
    public int rob(int[] nums) {
        int n = nums.length;
        int prev1 = nums[0];
        int prev2 = 0;
        int current = 0;
        for (int i = 1; i < n; i++) {
            int pick = nums[i] + prev2;
            int notpick = prev1;
            current = Math.max(pick, notpick);
            prev2 = prev1;
            prev1 = current;
        }
        return prev1;
    }


}