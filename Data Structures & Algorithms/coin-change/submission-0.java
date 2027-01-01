class Solution {
    public int coinChange(int[] coins, int amount) {
        // sanity check
        if (amount < 0) {
            return -1;
        }
        if (amount == 0) {
            return 0;
        }
        if ((coins == null || coins.length == 0) && amount > 0) {
            return -1;
        }

        // f[i] represents the min num of coins making up the amount i
        // f[i] = min(f[i - c[j]] + 1) where only consider f[i - c[j]] >= 0
        int[] f = new int[amount + 1];
        f[0] = 0;
        for (int i = 1; i < f.length; i++) {
            f[i] = -1; // initialize f array to -1
            int count = Integer.MAX_VALUE;
            for (int c : coins) {
                if (i - c < 0 || f[i - c] == -1) {
                    continue;
                }

                count = Math.min(count, f[i - c] + 1);
            }
            f[i] = count == Integer.MAX_VALUE ? -1 : count;
        }

        return f[f.length - 1];
    }
}
