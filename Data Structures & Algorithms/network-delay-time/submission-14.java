class Solution {
    // time: O(EV) and can be improved to O((E + V)lgV) if the pq trigger heapify when distance change
    // space: O(V+E)
    public int networkDelayTime(int[][] times, int n, int k) {
        // sanity check
        if (times == null || times.length == 0 || n < 2 || k < 1 || k > n) {
            return 0;
        }

        // build graph
        Map<Integer, Node> nodeMap = buildGraph(times, n);

        // use Dijkstra algo to track from src to all node's shorest distance 
        Set<Node> completed = new HashSet<>();
        PriorityQueue<Node> pq = new PriorityQueue<>(new Comparator<>(){
            public int compare(Node a, Node b) {
                if (a.distance < b.distance) {
                    return -1;
                }
                if (a.distance > b.distance) {
                    return 1;
                }
                return 0;
            }
        });
        int minTime = 0;
        Node src = nodeMap.get(k);
        src.distance = 0;
        pq.offer(src);
        while (!pq.isEmpty()) {
            Node curt = pq.poll();
            completed.add(curt);
            minTime = curt.distance;
            for (Map.Entry<Node, Integer> e : curt.neighbors.entrySet()) {
                Node neighbor = e.getKey();
                if (completed.contains(neighbor)) {
                    continue;
                }

                // update neighbor distance
                neighbor.distance = Math.min(curt.distance + e.getValue(), neighbor.distance);

                // queue neighbor if not in queue
                // for Java let's dequeue and enqueue again to re-prioritize due to distance update
                pq.remove(neighbor);
                pq.offer(neighbor);
            }
        }

        if (completed.size() != n) {
            return -1;
        }
        return minTime;
    }

    private Map<Integer, Node> buildGraph(int[][] times, int n) {
        Map<Integer, Node> nodeMap = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            nodeMap.put(i, new Node(i));
        }

        // connect edges
        for (int[] t : times) {
            Node a = nodeMap.get(t[0]);
            Node b = nodeMap.get(t[1]);
            a.neighbors.put(b, t[2]);
        }
        return nodeMap;
    }

    private class Node {
        private final Map<Node, Integer> neighbors = new HashMap<>();
        private int distance = Integer.MAX_VALUE;
        private int val;
        private Node(int val) {
            this.val = val;
        }
    }
}
