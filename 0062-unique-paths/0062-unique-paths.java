class Solution {
    public int dp[][];
    public int m;
    public int n;
    public int find (int i, int j) {
        if (i == 0 && j == 0) {
             return 1;
        }
        if (i < 0 || j < 0) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        return dp[i][j] = find (i - 1, j) + find (i, j - 1);
    }
    public int uniquePaths(int m, int n) {
        this.m = m;
        this.n = n;
        dp = new int[m][n];
        for (int row[]: dp) {
            Arrays.fill(row, -1);
        }
        return find (m - 1, n - 1);
    }
}