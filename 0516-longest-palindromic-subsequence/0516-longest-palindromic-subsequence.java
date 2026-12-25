class Solution {
    public String s1;
    public String s2;
    public int dp[][];
    public int find (int index1, int index2) {
        if (index1 < 0 || index2 < 0) {
            return 0;
        }
        if (dp[index1][index2] != -1) {
            return dp[index1][index2];
        }
        if (s1.charAt(index1) == s2.charAt(index2)) {
            return 1 + find (index1-1, index2 - 1);
        }
        return dp[index1][index2] = Math.max(find (index1-1, index2), find (index1, index2 - 1));
    }
    public int longestPalindromeSubseq(String s) {
        this.s1 = s;
        this.s2 = new StringBuilder(s).reverse().toString();
        int length = s.length();
        this.dp = new int[length+1][length+1];
        for (int rows[] : dp) {
            Arrays.fill (rows, -1);
        }
        return find (length - 1, length - 1);
        //return dp[length - 1][length - 1];
    }
}