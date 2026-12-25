class Solution {
    public int minCostConnectPoints(int[][] points) {
        // sanity check
        if (points == null || points.length == 0) {
            return 0;
        }

        // build graph
        Map<Integer, Node> nodeMap = buildGraph(points);

        // pick edges with MST and return the min cost
        PriorityQueue<Edge> pq = new PriorityQueue<>(new Comparator<>(){
            public int compare(Edge a, Edge b) {
                if (a.length == b.length) {
                    return 0;
                }
                if (a.length < b.length) {
                    return -1;
                }
                return 1;
            }
        });
        Set<Node> visited = new HashSet<>();
        int cost = 0;
        Node src = nodeMap.get(0);
        visited.add(src);
        for (Edge e : src.edges) {
            pq.offer(e);
        }
        while (!pq.isEmpty() && visited.size() < points.length) {
            Edge e = pq.poll();
            if (visited.contains(e.src) && visited.contains(e.dest)) {
                continue;
            }

            // pick the edge
            cost = cost + e.length;
            if (!visited.contains(e.src)) {
                visited.add(e.src);
                for (Edge ne : e.src.edges) {
                    pq.offer(ne);
                }
            }
            if (!visited.contains(e.dest)) {
                visited.add(e.dest);
                for (Edge ne : e.dest.edges) {
                    pq.offer(ne);
                }
            }
        }
        return cost;
    }

    private Map<Integer, Node> buildGraph(int[][] points) {
        // create nodes
        Map<Integer, Node> nodeMap = new HashMap<>();
        for (int i = 0; i < points.length; i++) {
            Node n = new Node(i, points[i][0], points[i][1]);
            nodeMap.put(i, n);
        }

        // create edges
        for (int i = 0; i < points.length; i++) {
            for (int j = i + 1; j < points.length; j++) {
                Node a = nodeMap.get(i);
                Node b = nodeMap.get(j);

                Edge e = new Edge(a, b);
                a.edges.add(e);
                b.edges.add(e);
            }
        }

        return nodeMap;
    }

    private class Edge {
        private final Node src;
        private final Node dest;
        private final int length;
        private Edge(Node src, Node dest) {
            this.src = src;
            this.dest = dest;
            this.length = Math.abs(src.x - dest.x) + Math.abs(src.y - dest.y);
        }
    }

    private class Node {
        private final int id;
        private final int x;
        private final int y;
        private final List<Edge> edges = new ArrayList<>();
        private Node(int id, int x, int y) {
            this.id = id;
            this.x = x;
            this.y = y;
        }
    }
}
