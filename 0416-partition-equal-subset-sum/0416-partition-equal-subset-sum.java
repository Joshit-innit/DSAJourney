class Solution {
    public Boolean dp[][];
    public int nums[];
    public boolean find (int index, int target) {
        if (target == 0) {
            return true;
        }
        if (index == 0) {
            return nums[0] == target;
        }
        if (dp[index][target] != null) {
            return dp[index][target];
        }
        boolean notTake = find (index - 1, target);
        boolean take = false;
        if (target >= nums[index]) {
            take = find (index - 1, target - nums[index]);
        }

        return dp[index][target] = take || notTake;
    }
    public boolean canPartition(int[] nums) {
        int sum = Arrays.stream(nums).sum();
        if (sum % 2 != 0) {
            return false;
        }
        this.nums = nums;
        this.dp = new Boolean[nums.length + 1][sum/2 + 1];

        return find (nums.length - 1, sum / 2);
    }
}