class Solution {
    // time: O(V + E)
    // space: O(V + E)
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // sanity check
        if (numCourses <= 0 || prerequisites == null) {
            return new int[0];
        }

        // build graph
        Deque<Node> dq = buildGraph(numCourses, prerequisites);

        // traverse the graph with constaints that only node(course) with indegree == 0 is read to enqueue(take)
        return findOrder(dq, numCourses);
    }

    private Deque<Node> buildGraph(int numCourses, int[][] prerequisites) {
        Deque<Node> dq = new ArrayDeque<>();
        Map<Integer, Node> graph = new HashMap<>();
        // build course nodes
        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new Node(i));
        }

        // link nodes with prerequisites
        for (int[] p : prerequisites) {
            Node src = graph.get(p[1]);
            Node dest = graph.get(p[0]);
            src.neighbors.add(dest);
            dest.indegree++;
        }

        // prepare the src nodes with 0 indegrees
        for (Node n : graph.values()) {
            if (n.indegree == 0) {
                dq.offerLast(n);
            }
        }
        
        return dq;
    }
    
    private int[] findOrder(Deque<Node> dq, int numCourses) {
        List<Integer> order = new ArrayList<>();
        int count = 0;
        while (!dq.isEmpty()) {
            Node curt = dq.pollFirst();
            order.add(curt.val);
            count++;

            // decrease indegree of neighbors and enqueu is any reach 0
            for (Node n : curt.neighbors) {
                n.indegree--;
                if (n.indegree == 0) {
                    dq.offerLast(n);
                }
            }
        }
        
        if (order.size() != numCourses) {
            return new int[0];
        }
        
        int[] result = new int[numCourses];
        for (int i = 0; i < result.length; i++) {
            result[i] = order.get(i);
        }
        return result;
    }

    private class Node {
        private int val;
        private int indegree = 0;
        private final List<Node> neighbors = new ArrayList<>();
        private Node(int val) {
            this.val = val;
        }
    }
}
