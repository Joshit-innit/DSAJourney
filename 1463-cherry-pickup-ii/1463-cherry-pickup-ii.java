class Solution {
    public int n;
    public int m;
    public int dp[][][];
    public int grid[][];
    public int find (int i, int j1, int j2) {
        if (j1 < 0 || j2 < 0 || j1 >= m || j2 >= m) {
            return Integer.MIN_VALUE;
        }
        if (dp[i][j1][j2] != -1) {
            return dp[i][j1][j2];
        }
        if (i == n -1) {
            if (j1 == j2) {
                return grid[i][j1];
            }
            else {
                return grid[i][j1] + grid[i][j2];
            }
        }
        int maxi = Integer.MIN_VALUE;
        for (int dj1 = -1; dj1 < 2; dj1++) {
            for (int dj2 = -1; dj2 < 2; dj2++) {
                if (j1 == j2) {
                    maxi = Math.max(maxi, grid[i][j1] + find(i+1, j1 + dj1, j2 + dj2));
                }
                else {
                    maxi = Math.max(maxi, grid[i][j1] + grid[i][j2]+ find(i+1, j1 + dj1, j2 + dj2));
                }
            }
        }
        return dp[i][j1][j2] = maxi;

    }
    public int cherryPickup(int[][] grid) {
        this.n = grid.length;
        this.m = grid[0].length;
        this.grid = grid;
        dp = new int[n][m][m];
        for (int mt[][] : dp) {
            for (int row[] : mt) {
                Arrays.fill(row, -1);
            }
        }
        return find (0, 0, m - 1);
    }
}