class Solution {
    // time: O(n)
    // space: O(n)
    public int climbStairs(int n) {
        // sanity check
        if (n < 1) {
            return 1;
        } else if (n == 1) {
            return 1;
        } else if (n == 2) {
            return 2;
        }

        // f(n) = f(n - 1) + f(n - 2)
        // f(n) represents the result reaching n
        int[] f = new int[n + 1];
        f[1] = 1;
        f[2] = 2;
        for (int i = 3; i < f.length; i++) {
            f[i] = f[i - 1] + f[i - 2];
        }
        return f[n];
    }
}
