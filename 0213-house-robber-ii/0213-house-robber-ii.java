class Solution {
    public int find (int[] nums) {
        int n = nums.length;
        int prev1 = nums[0];
        int prev2 = 0;
        int current = 0;
        for (int i = 1; i < n; i++) {
            int take = nums[i] + prev2;
            int notTake = prev1;
            current = Math.max(take, notTake);
            prev2 = prev1;
            prev1 = current;

        }
        return current;
    }
    public int rob(int[] nums) {
        int n = nums.length;
        int temp1[] = new int[n];
        int temp2[] = new int[n];
        if (n == 1) {
            return nums[0];
        }
        for (int i = 0; i < n; i++) {
            if (i != 0) temp1[i] = nums[i];
            if (i != n - 1) temp2[i] = nums[i];
        }
        return Math.max(find(temp1), find(temp2));
    }
}