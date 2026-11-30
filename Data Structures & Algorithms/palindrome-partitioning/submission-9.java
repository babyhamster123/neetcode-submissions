class Solution {
    public List<List<String>> partition(String s) {
        // sanity check
        List<List<String>> result = new ArrayList<>();
        if (s == null || s.isEmpty()) {
            return result;
        }

        // search
        search(s, 0, new StringBuilder(), new ArrayList<>(), result);
        return result;
    }

    private void search(String s, int i, StringBuilder substring, List<String> palindromes, List<List<String>> result) {
        // termination check
        if (i >= s.length()) {
            if (isPalindrome(substring.toString())) {
                palindromes.add(substring.toString());
                result.add(new ArrayList<>(palindromes));
                palindromes.removeLast();
            }
            return;
        }

        char c = s.charAt(i);
        // keep appending
        substring.append(c);
        search(s, i + 1, substring, palindromes, result);

        // new substring
        if (isPalindrome(substring.toString())) {
            palindromes.add(substring.toString());
            search(s, i + 1, new StringBuilder(), palindromes, result);
            palindromes.removeLast();
        }
        substring.deleteCharAt(substring.length() - 1);
    }

    private boolean isPalindrome(String s) {
        // sanity check
        if (s == null || s.isEmpty()) {
            return false;
        }

        for (int i = 0, j = s.length() - 1; i < j; i++, j--) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
        }
        return true;
    }
}
