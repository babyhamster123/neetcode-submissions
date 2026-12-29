class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        // sanity check

        // build graph
        Map<Integer, Node> nodeMap = buildGraph(n, flights);

        // use Dijaskra algo
        PriorityQueue<State> pq = new PriorityQueue<>(new Comparator<>(){
            public int compare(State a, State b) {
                if (a.cost == b.cost) {
                    return 0;
                }
                if (a.cost < b.cost) {
                    return -1;
                }
                return 1;
            }
        });
        Map<Node, Integer> minStops = new HashMap<>();
        pq.offer(new State(nodeMap.get(src), 0, 0));
        while (!pq.isEmpty()) {
            State curt = pq.poll();
            if (curt.node.name == dst) {
                return curt.cost;
            }

            // expand
            if (curt.stops >= minStops.getOrDefault(curt.node, Integer.MAX_VALUE)) {
                continue;
            }
            minStops.put(curt.node, curt.stops);
            if (curt.stops > k) { // skip expanding if already hit the stop limit
                continue;
            }
            for (Map.Entry<Node, Integer> edge : curt.node.neighbors.entrySet()) {
                Node neighbor = edge.getKey();
                int cost = edge.getValue();
                pq.offer(new State(neighbor, curt.cost + cost, curt.stops + 1));
            }
        }
        
        return -1;
    }

    private class State {
        private final Node node;
        private final int cost;
        private final int stops;

        private State(Node node, int cost, int stops) {
            this.node = node;
            this.cost = cost;
            this.stops = stops;
        }
    }

    private Map<Integer, Node> buildGraph(int airports, int[][] flights) {
        // create nodes
        Map<Integer, Node> nodeMap = new HashMap<>();
        for (int i = 0; i < airports; i++) {
            Node n = new Node(i);
            nodeMap.put(i, n);
        }
 
        // connect nodes
        for (int[] f : flights) {
            Node src = nodeMap.get(f[0]);
            Node dest = nodeMap.get(f[1]);
            int cost = f[2];
            src.neighbors.put(dest, cost);
        }

        return nodeMap;
    }

    private class Node {
        private final int name;
        private final Map<Node, Integer> neighbors = new HashMap<>();
        private Node(int name) {
            this.name = name;
        }
    }
}
