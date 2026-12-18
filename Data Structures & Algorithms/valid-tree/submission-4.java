class Solution {
    // time: O(E + V)
    // space: O(E + V)
    public boolean validTree(int n, int[][] edges) {
        // sanity check
        if (n <= 0 || edges == null) {
            return false;
        }

        // to make a tree, at least V = E + 1 where V is the # of vertex and E is the # of edges
        if (n != edges.length + 1) {
            return false;
        }

        // check if there is isolated node by traversal
        // buid graph
        // traverse
        Map<Integer, Node> nodeMap = buildGraph(n, edges);
        Node src = nodeMap.get(0);
        Set<Node> visited = new HashSet<>();
        traverse(src, visited);
        return visited.size() == n;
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
