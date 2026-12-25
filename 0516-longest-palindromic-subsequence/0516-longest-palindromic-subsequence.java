class Solution {
    public int dp[][];
    // public int find (int index1, int index2) {
    //     if (index1 < 0 || index2 < 0) {
    //         return 0;
    //     }
    //     if (dp[index1][index2] != -1) {
    //         return dp[index1][index2];
    //     }
    //     if (s1.charAt(index1) == s2.charAt(index2)) {
    //         return 1 + find (index1-1, index2 - 1);
    //     }
    //     return dp[index1][index2] = Math.max(find (index1-1, index2), find (index1, index2 - 1));
    // }
    public int longestPalindromeSubseq(String s1) {
        String s2 = new StringBuilder(s1).reverse().toString();
        int n = s1.length();
        this.dp = new int[n+1][n+1];
       
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i-1][j-1];
                }else {
                    dp[i][j] = Math.max (dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        return dp[n][n];

    }
}