class Solution {
    // time: O(C + V + E)
    // space: O(V + E)
    public String foreignDictionary(String[] words) {
        StringBuilder result = new StringBuilder();
        // sanity check
        if (words == null || words.length == 0) {
            return "";
        }

        // build graph
        Map<Character, Node> graph = buildGraph(words);
        if (graph == null) { // invalid input
            return "";
        }

        // topological sort
        Deque<Node> dq = new ArrayDeque<>();
        for (Node n : graph.values()) {
            if (n.indegree == 0) {
                dq.offerLast(n);
            }
        }
        while (!dq.isEmpty()) {
            Node n = dq.pollFirst();
            result.append(n.name);

            for (Node neighbor : n.neighbors) {
                neighbor.indegree--;
                if (neighbor.indegree == 0) {
                    dq.offerLast(neighbor);
                }
            }
        }

        if (result.length() != graph.size()) {
            return "";
        }
        return result.toString();
    }

    private Map<Character, Node> buildGraph(String[] words) {
        Map<Character, Node> graph = new HashMap<>();

        // build nodes
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                char c = word.charAt(i);
                updateGraph(c, graph);
            }
        }

        // connect nodes
        for (int i = 1; i < words.length; i++) {
            String w1 = words[i - 1];
            String w2 = words[i];
            if (!order(w1, w2, graph)) {
                return null;
            }
        }
        return graph;
    }

    private boolean order(String w1, String w2, Map<Character, Node> graph) {
        for (int i = 0; i < w1.length(); i++) {
            if (i >= w2.length()) {
                return false;
            }
            char c1 = w1.charAt(i);
            char c2 = w2.charAt(i);
            if (c1 == c2) {
                continue;
            }

            Node n1 = graph.get(c1);
            Node n2 = graph.get(c2);
            if (!n1.neighbors.contains(n2)) {
                n1.neighbors.add(n2);
                n2.indegree++;
            }
            break;
        }
        return true;
    }

    private void updateGraph(char letter, Map<Character, Node> graph) {
        if (graph.containsKey(letter)) {
            return;
        }
        graph.put(letter, new Node(letter));
    }

    private class Node {
        private char name;
        private int indegree = 0;
        private Set<Node> neighbors = new HashSet<>();
        private Node(char name) {
            this.name = name;
        }
    }
}
