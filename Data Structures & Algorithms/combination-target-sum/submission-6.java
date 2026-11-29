class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        // sanity check
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> combination = new ArrayList<>();
        if (candidates == null || target <= 0) {
            return result;
        }

        // we will search all the combinations/permutations with recursion and return those sum as
        // target
        combinationSum(candidates, 0, target, combination, result);
        return result;
    }

    private void combinationSum(int[] candidates, int i, int target, List<Integer> combination, List<List<Integer>> result) {
        // sanity check
        if (i >= candidates.length || target < 0) {
            return;
        }
        // add to result if combination found
        if (target == 0) {
            result.add(new ArrayList<>(combination));
            return;
        }

        // search
        // skip current index
        combinationSum(candidates, i + 1, target, combination, result);

        // pick current index
        combination.add(candidates[i]);
        combinationSum(candidates, i, target - candidates[i], combination, result);
        combination.remove(combination.size() - 1);
    }
}
