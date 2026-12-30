class Solution {

    // time: O(n)
    // space: O(n)
    public int rob(int[] nums) {
        // sanity check
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (nums.length == 1) {
            return nums[0];
        }

        return Math.max(rob1(Arrays.copyOfRange(nums, 1, nums.length)), rob1(Arrays.copyOfRange(nums, 0, nums.length - 1)));
    }

    public int rob1(int[] nums) {
        // sanity check
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (nums.length == 1) {
            return nums[0];
        }

        // f[i]: maximum amount we can rob from houses [0, i],
        // regardless of whether we rob house i.
        // f[n] = max(f[n - 2] + num[n], f[n - 1])
        int[] f = new int[nums.length];
        f[0] = nums[0];
        f[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < f.length; i++) {
            f[i] = Math.max(f[i - 2] + nums[i], f[i - 1]);
        }
        return f[f.length - 1];
    }
}
