class Solution {
    public List<List<Integer>> triangle;
    public int m;
    public int dp[][];
    // Memoization technique
    // public int find (int i, int j) {
    //     if (i == m - 1) {
    //         return triangle.get(i).get(j);
    //     }
    //     if (dp[i][j] != -1) {
    //         return dp[i][j];
    //     }
    //     return dp[i][j] = triangle.get(i).get(j) + Math.min(find(i+1, j), find(i+1, j+1));
    // }

    public int minimumTotal(List<List<Integer>> triangle) {
        this.triangle = triangle;
        this.m = triangle.size();
        dp = new int[m][m];
        for (int rows[] : dp) {
            Arrays.fill(rows, -1);
        }


        // Tabulation
        for (int j = 0; j < m; j++) {
            dp[m - 1][j] = triangle.get(m-1).get(j);
        }

        for (int row = m - 2; row >= 0; row--) {
            for (int col = row; col >= 0; col--) {
                dp[row][col] = triangle.get(row).get(col) + Math.min(dp[row+1][col], dp[row+1][col+1]);
            }
        }
        return dp[0][0];
        
    }
}