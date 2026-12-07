class Solution {

    // 1. Memoization
    // public int dp[] = new int[46];
    // public int climbStairs(int n) {
    //     if (n <= 2) {
    //         return n;
    //     }
    //     if (dp[n] != 0) {
    //         return dp[n];
    //     }
    //     return dp[n] = climbStairs(n - 1) + climbStairs(n - 2);
    // }

    // Space Optimized DP using prev and prev2
    public int climbStairs(int n) {
        if (n <= 2) {
            return n;
        }

        int prev = 2;
        int prev2 = 1;
        int current = 0;
        for (int i = 3; i <= n; i++) {
            current = prev + prev2;
            prev2 = prev;
            prev = current;
        }
        return current;
    }

}