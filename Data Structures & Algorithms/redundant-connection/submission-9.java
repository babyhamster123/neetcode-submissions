class Solution {
    // time: O(E + V)
    // space: O(E + V)
    public int[] findRedundantConnection(int[][] edges) {
        // sanity check
        if (edges == null || edges.length <= 1) {
            return null;
        }

        // build graph 
        Map<Integer, Node> nodeMap = buildGraph(edges.length, edges);

        // trim leaves of the graph till there is no leaves, ie, only the cycle
        for (Node n : nodeMap.values()) {
            trim(n);
        }

        // scan edges from back and return once there is an edge with both nodes in has degree as 2
        for (int i = edges.length - 1; i >= 0; i--) {
            int[] e = edges[i];
            Node n1 = nodeMap.get(e[0]);
            Node n2 = nodeMap.get(e[1]);
            if (n1.neighbors.size() == 2 && n2.neighbors.size() == 2) {
                return e;

            }
        }
        return null;
    }

    private void trim(Node n) {
        Deque<Node> dq = new ArrayDeque<>();
        dq.offerLast(n);
        while (!dq.isEmpty()) {
            n = dq.pollFirst();
            if (n.neighbors.size() == 1) {
                Node neighbor = n.neighbors.iterator().next();
                n.neighbors.remove(neighbor);
                neighbor.neighbors.remove(n);
                dq.offerLast(neighbor);
            }
        }
    }

    private Map<Integer, Node> buildGraph(int n, int[][] edges) {
        // initialize the nodeMap
        Map<Integer, Node> nodeMap = new HashMap<>();
        for (int i = 1; i <= n; i++) {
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
        private final Set<Node> neighbors = new HashSet<>();
        private Node(int val) {
            this.val = val;
        }
    }
}


