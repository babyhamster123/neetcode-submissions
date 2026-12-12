class Solution {
    // time: O(V + E)
    // space: O(V + E)
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // sanity check
        if (numCourses <= 0 || prerequisites == null || prerequisites.length == 0 || prerequisites[0].length == 0) {
            return true;
        }

        // build graph
        Deque<Node> dq = buildGraph(numCourses, prerequisites);

        // traverse the graph with constaints that only node(course) with indegree == 0 is read to enqueue(take)
        return canFinish(dq, numCourses);
    }

    private Deque<Node> buildGraph(int numCourses, int[][] prerequisites) {
        Deque<Node> dq = new ArrayDeque<>();
        Map<Integer, Node> graph = new HashMap<>();
        // build course nodes
        for (int i = 0; i < numCourses; i++) {
            graph.put(i, new Node());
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
    
    private boolean canFinish(Deque<Node> dq, int targetCount) {
        int count = 0;
        while (!dq.isEmpty()) {
            Node curt = dq.pollFirst();
            count++;
            if (count >= targetCount) {
                return true;
            }

            // decrease indegree of neighbors and enqueu is any reach 0
            for (Node n : curt.neighbors) {
                n.indegree--;
                if (n.indegree == 0) {
                    dq.offerLast(n);
                }
            }
        }
        
        return false; 
    }

    private class Node {
        private int indegree = 0;
        private final List<Node> neighbors = new ArrayList<>();

    }
}
