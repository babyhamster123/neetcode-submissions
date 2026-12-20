class Solution {
    // time: O(n ^ 2)
    // space: O(n)
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        // sanity check
        if (beginWord == null || endWord == null) {
            return 0;
        }
        if (!wordList.contains(endWord)) {
            return 0;
        }

        // BFS traverse form beginWord to the endWord with constaint that only enqueue the word
        // which is 1 distance away each step
        int length = 0;
        Set<String> visited = new HashSet<>();
        Deque<String> dq = new ArrayDeque<>();
        dq.offerLast(beginWord);
        visited.add(beginWord);
        while (!dq.isEmpty()) {
            int size = dq.size();
            length++;
            for (int i = 0; i < size; i++) {
                String from = dq.pollFirst();
                if (from.equals(endWord)) {
                    return length;
                }

                for (String to : wordList) {
                    if (visited.contains(to)) {
                        continue;
                    }

                    if (distance(from, to) == 1) {
                        visited.add(to);
                        dq.offerLast(to);
                    }
                }
            }
        }
        return 0;
    }

    private int distance(String a, String b) {
        int distance = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) == b.charAt(i)) {
                continue;
            }
            distance++;
        }
        return distance;
    }
}
