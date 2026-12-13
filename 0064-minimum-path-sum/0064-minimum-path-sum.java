class Solution {
    public int[][] grid;
    public int[][] dp;
    public int find (int i, int j) {
        if (i < 0 || j < 0) {
            return Integer.MAX_VALUE;
        }
        if (i == 0 && j == 0) {
            return grid[i][j];
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        

        return dp[i][j] = grid[i][j] + Math.min(find(i-1, j), find (i, j - 1));
    }
    public int minPathSum(int[][] grid) {
        this.grid = grid;
        int m = grid.length;
        int n = grid[0].length;
        dp = new int[m][n];
        for (int row[] : dp) {
            Arrays.fill(row, -1);
        }
        return find (m-1, n-1);
    }
}