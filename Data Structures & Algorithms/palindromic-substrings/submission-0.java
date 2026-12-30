class Solution {
    // time: O(n^2)
    // space: O(n^2)
    public int countSubstrings(String s) {
        // sanity check
        if (s == null || s.isEmpty()) {
            return 0;
        }

        // f[i][j] represnet if the substring inclusive among index i, j is palindrome
        char[] sc = s.toCharArray();
        int count = 0;
        boolean[][] f = new boolean[sc.length][sc.length];
        for (int j = 0; j < sc.length; j++) {
            for (int i = 0; i <= j; i++){
                if (i == j) {
                    f[i][j] = true;
                } else if (i + 1 == j) {
                    f[i][j] = sc[i] == sc[j];
                } else {
                    f[i][j] = f[i + 1][j - 1] && sc[i] == sc[j];
                }

                if (f[i][j]) {
                    count++;
                }
            }
        }
        return count;
    }
}
