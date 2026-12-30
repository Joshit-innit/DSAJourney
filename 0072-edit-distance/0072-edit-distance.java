class Solution {
    int dp[][];
    String s1;
    String s2;

    public int find(int i, int j) {
        if (i < 0) {
            return j + 1;
        }
        if (j < 0) {
            return i + 1;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        if (s1.charAt(i) == s2.charAt(j)) {
            return find(i - 1, j - 1);
        }
        return dp[i][j] = 1 + Math.min(find(i, j - 1), Math.min(find(i - 1, j), find(i - 1, j - 1)));
    }

    public int minDistance(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        int n = s1.length();
        int m = s2.length();
        dp = new int[n][m];
        for (int rows[] : dp) Arrays.fill(rows, -1);
        return find(n - 1, m - 1);

    }
}