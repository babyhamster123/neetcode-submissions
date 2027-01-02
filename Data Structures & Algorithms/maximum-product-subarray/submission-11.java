class Solution {
    // time: O(n)
    // space: O(n)
    public int maxProduct(int[] nums) {
        // sanity check
        if (nums == null || nums.length == 0) {
            return 0;
        }

        // max[i] and min[i] indicates the max and min subarray ending at index i regardless of the 
        // start index
        // max[i] = max(max[i - 1] * nums[i], min[i - 1] * nums[i], nums[i]);
        // min[i] = min(max[i - 1] * nums[i], min[i - 1] * nums[i], nums[i]);
        int[] max = new int[nums.length];
        int[] min = new int[nums.length];
        max[0] = nums[0];
        min[0] = nums[0];
        int result = nums[0];
        for (int i = 1; i < nums.length; i++) {
            max[i] = max(max[i - 1] * nums[i], min[i - 1] * nums[i], nums[i]);
            min[i] = min(max[i - 1] * nums[i], min[i - 1] * nums[i], nums[i]);
            result = Math.max(result, max[i]);
        }

        return result;
    }

    private int max(int a, int b, int c) {
        return Math.max(Math.max(a, b), c);
    }

    private int min(int a, int b, int c) {
        return Math.min(Math.min(a, b), c);
    }
}
