class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = operations.length;
        int m = nums.length;
        for (int i = 0; i < m; i++) {
                map.put(nums[i], i); // key : value
        }
        for (int i = 0; i < n; i++) {
            int oldValue = operations[i][0];
            int newValue = operations[i][1];

            int index = map.get(oldValue);
            nums[index] = newValue;
            map.remove(oldValue);
            map.put(newValue, index);
        }
        return nums;
    }
}