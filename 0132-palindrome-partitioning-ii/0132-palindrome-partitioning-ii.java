class Solution {
    public int dp[];
    public String s;
    public boolean isPalindrome(int start, int end) {
        while (start <= end) {
            if (s.charAt(start) != s.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
    public int find (int index) {
        if (index < 0) {
            return 0;
        }
        if (dp[index] != -1) {
            return dp[index];
        }
        int result = Integer.MAX_VALUE;
        for (int i = index; i >= 0; i--) {
            if (isPalindrome(i, index)) {
                int cuts = 1 + find (i - 1);
                result = Math.min (cuts, result);
            }
        }
        return dp[index] = result;
    }
    public int minCut(String s) {
        if (s.length() == 0 || s.length() == 1) {
            return 0;
        }
        dp = new int[s.length()];
        this.s = s;
        Arrays.fill(dp, -1);
        return find (s.length() - 1) - 1;
    }
}