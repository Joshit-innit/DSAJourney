class Solution {
    public String s1;
    public String s2;
    public int[][] dp;
    public int find (int index1, int index2) {
        if (index1 < 0 || index2 < 0) {
            return 0;
        }
        if (dp[index1][index2] != -1) {
            return dp[index1][index2];
        }
        if (s1.charAt(index1) == s2.charAt(index2)) {
            return 1 + find (index1 - 1, index2 - 1);
        }
        return dp[index1][index2] = Math.max(find (index1 - 1, index2), find (index1, index2 - 1));
    }
    public int longestCommonSubsequence(String text1, String text2) {
        int n1 = text1.length();
        int n2 = text2.length();
        dp = new int[n1][n2];
        for (int rows[] : dp) {
            Arrays.fill(rows, -1);
        }
        this.s1 = text1;
        this.s2 = text2;
        return find (n1 - 1, n2 - 1);
    }
}