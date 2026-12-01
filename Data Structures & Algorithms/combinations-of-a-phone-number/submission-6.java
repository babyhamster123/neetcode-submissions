class Solution {
    // time: O(n * 4^n)
    // space: O(n * 4^n)
    public List<String> letterCombinations(String digits) {
        // sanity check
        List<String> result = new ArrayList<>();
        if (digits == null || digits.isEmpty()) {
            return result;
        }

        Map<Integer, List<Character>> digitToLetters = getDigitToLetters();

        // search
        search(digits, 0, digitToLetters, new StringBuilder(), result);
        return result;
    }

    private void search(String digits, int i, Map<Integer, List<Character>> digitToLetters, StringBuilder path, List<String> result) {
        // termination check
        if (i >= digits.length()) {
            result.add(path.toString());
            return;
        }

        int digit = digits.charAt(i) - '0';
        List<Character> letters = digitToLetters.get(digit);
        for (char c : letters) {
            path.append(c);
            search(digits, i + 1, digitToLetters, path, result);
            path.deleteCharAt(path.length() - 1);
        }
    }

    private Map<Integer, List<Character>> getDigitToLetters() {
        return Map.of(
            2, List.of('a', 'b', 'c'),
            3, List.of('d', 'e', 'f'),
            4, List.of('g', 'h', 'i'),
            5, List.of('j', 'k', 'l'),
            6, List.of('m', 'n', 'o'),
            7, List.of('p', 'q', 'r', 's'),
            8, List.of('t', 'u', 'v'),
            9, List.of('w', 'x', 'y', 'z')
        );
    }
}
