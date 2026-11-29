class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        // sanity check
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> combination = new ArrayList<>();
        if (candidates == null || target <= 0) {
            return result;
        }

        // we will search all the combinations/permutations with recursion and return those sum as
        // target
        Arrays.sort(candidates);
        combinationSum2(candidates, 0, target, combination, result);
        return result;
    }

    private void combinationSum2(int[] candidates, int i, int target, List<Integer> combination, List<List<Integer>> result) {
        // sanity check
        if (target == 0) {
            result.add(new ArrayList<>(combination));
            return;
        }
        if (i >= candidates.length || target < 0) {
            return;
        }

        // search
        // skip current index and all duplicated following ones
        int j = i + 1;
        for (; j < candidates.length; j++) {
            if (candidates[j] != candidates[j - 1]) {
                break;
            }
        }
        combinationSum2(candidates, j, target, combination, result);

        // pick current index
        combination.add(candidates[i]);
        combinationSum2(candidates, i + 1, target - candidates[i], combination, result);
        combination.removeLast();
    }
}
