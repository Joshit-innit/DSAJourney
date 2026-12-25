class Solution {
    String s;
    public int dp[][];
    public int find (int p, int q) {
        if (p >= q) {
            return 0;
        }
        if (dp[p][q] != -1) {
            return dp[p][q];
        }
        if (s.charAt(p) != s.charAt(q)) {
            return dp[p][q] = 1 + Math.min(find (p + 1, q), find (p, q - 1));
        }
        return dp[p][q] = find (p + 1, q - 1);
    }
    public int minInsertions(String s) {
        this.s = s;
        int n = s.length();
        if (n == 0 || n == 1) return 0;
        this.dp = new int[n+1][n+1];
        for (int rows[] : dp) {
            Arrays.fill(rows, -1);
        }
        return find (0, s.length() - 1);
    }
}