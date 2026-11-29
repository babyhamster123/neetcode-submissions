class Solution {
    // time: O(2^n)
    // space: O(n * 2^n)
    public List<String> generateParenthesis(int n) {
        // sanity check
        List<String> result = new ArrayList<>();
        if (n <= 0) {
            return result;
        }

        // generate
        generate(n, 0, 0, new StringBuilder(), result);
        return result;
    }

    private void generate(int pair, int leftCount, int rightCount, StringBuilder path, List<String> result) {
        // sanity check
        if (rightCount >= pair) {
            result.add(path.toString());
            return;
        }

        // pick left
        if (leftCount < pair) {
            path.append('(');
            generate(pair, leftCount + 1, rightCount, path, result);
            path.deleteCharAt(path.length() - 1);
        }

        // pick right
        if (rightCount < leftCount) {
            path.append(')');
            generate(pair, leftCount, rightCount + 1, path, result);
            path.deleteCharAt(path.length() - 1);
        }
    }
}
