class Solution {
    public int rob(int[] nums) {
        // sanity check
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (nums.length == 1) {
            return nums[0];
        }

        // fn represents the max after checking the index n regardless of steel or no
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
