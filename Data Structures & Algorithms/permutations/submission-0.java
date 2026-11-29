class Solution {
    public List<List<Integer>> permute(int[] nums) {
        // sanity check
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return result;
        }

        // search
        permute(nums, new boolean[nums.length], new ArrayList<>(), result);
        return result;
    }

    private void permute(int[] nums, boolean[] picked, List<Integer> path, List<List<Integer>> result) {
        // sanity check
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            if (picked[i]) {
                continue;
            }
            picked[i] = true;
            path.add(nums[i]);
            permute(nums, picked, path, result);
            picked[i] = false;
            path.removeLast();
        }
    }
}
