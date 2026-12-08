class Solution {
    public int minimumAverageDifference(int[] nums) {
        long result = Integer.MAX_VALUE;
        int n = nums.length;
        long[] prefix = new long[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        long totalSum = prefix[n - 1];
        int index = 0;
        for (int i = 0; i < n; i++) {
            long leftAvg = prefix[i] / (i + 1);
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = (totalSum - prefix[i])/ (n - i - 1);
            }
            long temp = Math.abs (rightAvg - leftAvg);
            if (temp < result) {
                result = temp;
                index = i;
            }
        }
        return index;
    }
}