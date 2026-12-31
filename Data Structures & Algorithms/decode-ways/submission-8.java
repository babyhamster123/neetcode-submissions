class Solution {
    private final Map<String, Character> decodeMap = new HashMap<>();

    public Solution() {
        for (int i = 0; i < 26; i++) {
            decodeMap.put("" + (i + 1), (char)('A' + i));
        }
    }

    // time: O(n)
    // space: O(n)
    public int numDecodings(String s) {
        // sanity check
        if (s == null || s.isEmpty()) {
            return 0;
        }

        // f(i) represents the num of ways to decode of string ending at index i inclusively
        // f(i) = f(i) + f(i - 1) if valid at i + f(i - 2) if valid at i-1:i
        int[] f = new int[s.length()];
        for (int i = 0; i < f.length; i++) {
            if (i == 0) {
                f[0] = isValid(s.substring(0, 1)) ? 1 : 0;
            } else if (i == 1) {
                f[1] = isValid(s.substring(0, 2)) ? 1 : 0;
                if (isValid(s.substring(1, 2))) {
                    f[1] = f[1] + f[0];
                }
            } else {
                if (isValid(s.substring(i, i + 1))) {
                    f[i] = f[i] + f[i - 1];
                }
                if (isValid(s.substring(i - 1, i + 1))) {
                    f[i] = f[i] + f[i - 2];
                }
            }
        }
        return f[f.length - 1];
    }

    private boolean isValid(String s) {
        return decodeMap.containsKey(s);
    }
}
