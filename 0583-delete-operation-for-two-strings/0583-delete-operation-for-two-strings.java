class Solution {
    public int dp[][];
    String word1;
    String word2;
    public int lcs(int p, int q) {
        if (p < 0 || q < 0) {
            return 0;
        }
        if (dp[p][q] != -1) {
            return dp[p][q];
        }
        if (word1.charAt(p) == word2.charAt(q)) {
            return dp[p][q] = 1 + lcs (p - 1, q - 1);
        }
        return dp[p][q] = Math.max(lcs(p-1, q), lcs(p, q-1));
    }
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        this.word1 = word1;
        this.word2 = word2;
        dp = new int[n + 1][m + 1];
        for (int rows[] : dp) {
            Arrays.fill(rows, -1);
        }

        int lcs = lcs(n - 1, m - 1);
        return n + m - 2 * lcs;
    }
}