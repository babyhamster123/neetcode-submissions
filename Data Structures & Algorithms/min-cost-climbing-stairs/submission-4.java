class Solution {
    public int minCostClimbingStairs(int[] cost) {
        // sanity check
        if (cost == null || cost.length == 0) {
            return 0;
        }
        if (cost.length == 1) {
            return cost[0];
        }

        // fn: represnets the min cost reaching index n
        // fn = min(fn-1 + cost[n - 1], fn-2 + cost[n - 2])
        int[] f = new int[cost.length + 1];
        f[0] = 0;
        f[1] = 0;
        for (int i = 2; i < f.length; i++) {
            f[i] = Math.min(f[i - 1] + cost[i - 1], f[i - 2] + cost[i - 2]);
        }
        return f[f.length - 1];
    }
}
