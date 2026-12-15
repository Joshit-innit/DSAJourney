class Solution {
    public int dp[][];
    public int rows;
    public int cols;
    public int grid[][];

    // Memoization technique
    // public int find (int i , int j) {
    //     if (j < 0 || j >= cols) {
    //         return Integer.MAX_VALUE;
    //     }
    //     if (i == 0) {
    //         return grid[i][j];
    //     }
    //     if (dp[i][j] != -1) {
    //         return dp[i][j];
    //     }
    //     return dp[i][j] = grid[i][j] + Math.min(find (i-1, j), Math.min(find (i-1, j-1), find (i-1, j+1)));
    // }
    public int minFallingPathSum(int[][] matrix) {
        grid = matrix;
        this.rows = grid.length;
        this.cols = grid[0].length;
        dp = new int[rows][cols];
        int result = Integer.MAX_VALUE;
        for (int row[] : dp) {
            Arrays.fill(row, -1);
        }

        // Tabluation Technique
        for (int col = 0; col < cols; col++) {
            dp[0][col] = grid[0][col]; // Base cases in the first row
        }
        for (int row = 1; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int up = grid[row][col] + dp[row - 1][col];
                // Handle the out of bounds as well
                int ld = col - 1 < 0 ? Integer.MAX_VALUE : grid[row][col] + dp[row-1][col-1];
                int rd = col + 1>= cols ? Integer.MAX_VALUE : grid[row][col] + dp[row-1][col+1];
                dp[row][col] = Math.min(up, Math.min(ld, rd));
            }
        }
        for (int i = 0; i < cols; i++) {
            result = Math.min(dp[rows - 1][i], result);
        }
        return result;
    }
}