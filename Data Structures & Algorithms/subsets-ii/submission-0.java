class Solution {
    // time: O(n2^n)
    // space: O(n2^n)
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        // sanity check
        List<List<Integer>> result = new ArrayList<>();
        if (nums == null || nums.length == 0) {
            return result;
        }

        // traverse
        Arrays.sort(nums);
        List<Integer> path = new ArrayList<>();
        subsets(nums, 0, path, result);
        return result;
    }

    private void subsets(int[] nums, int i, List<Integer> path, List<List<Integer>> result) {
        // sanity check
        if (i >= nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }

        // skip current and its following duplicated nums
        int j = i + 1;
        for (; j < nums.length; j++) {
            if (nums[j] != nums[j - 1]) {
                break;
            }
        }
        subsets(nums, j, path, result);

        // pick current
        path.add(nums[i]);
        subsets(nums, i + 1, path, result);
        path.removeLast();
    }
}
