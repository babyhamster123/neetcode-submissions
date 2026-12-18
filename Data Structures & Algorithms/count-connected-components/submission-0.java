class Solution {
    // time: O(E + V)
    // space: O(E + V)
    public int countComponents(int n, int[][] edges) {
        // sanity check
        if (n < 0 || edges == null) {
            return 0;
        }

        // build graph
        Map<Integer, Node> nodeMap = buildGraph(n, edges);

        // traverse all nodes and count the time visited changed size
        int count = 0;
        Set<Node> visited = new HashSet<>();
        for (int i = 0; i < n; i++) {
            Node src = nodeMap.get(i);
            int visitedSize = visited.size();
            traverse(src, visited);
            if (visitedSize != visited.size()) {
                count++;
            }
        }
        return count;
    }

    private void traverse(Node src, Set<Node> visited) {
        // termination check
        if (src == null || visited.contains(src)) {
            return;
        }

        // traverse
        visited.add(src);
        for (Node neighbor : src.neighbors) {
            traverse(neighbor, visited);
        }
    }

    private Map<Integer, Node> buildGraph(int n, int[][] edges) {
        // initialize the nodeMap
        Map<Integer, Node> nodeMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            nodeMap.put(i, new Node(i));
        }

        // connect edges
        for (int[] e : edges) {
            Node a = nodeMap.get(e[0]);
            Node b = nodeMap.get(e[1]);
            a.neighbors.add(b);
            b.neighbors.add(a);
        }

        return nodeMap;
    }

    private class Node {
        private final int val;
        private final List<Node> neighbors = new ArrayList<>();
        private Node(int val) {
            this.val = val;
        }
    }
}
