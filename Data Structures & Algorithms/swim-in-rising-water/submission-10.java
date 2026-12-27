class Solution {
    private final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    // time: O((V + E)lgV) assuming the pq.remove is lgn in a alternavie pq implementation
    // space: O(V + E)
    public int swimInWater(int[][] grid) {
        // sanity check
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        // build graph
        Map<List<Integer>, Node> nodeMap = buildGraph(grid);

        // use Dijkstra algo
        PriorityQueue<Node> pq = new PriorityQueue<>(new Comparator<>(){
            public int compare(Node a, Node b) {
                if (a.cost < b.cost) {
                    return -1;
                }
                if (a.cost > b.cost) {
                    return 1;
                }
                return 0;
            }
        });
        Node src = nodeMap.get(List.of(0, 0));
        Set<Node> completed = new HashSet<>();
        pq.offer(src);
        while (!pq.isEmpty()) {
            Node curt = pq.poll();
            completed.add(curt);

            for (Node n : curt.neighbors) {
                if (completed.contains(n)) {
                    continue;
                }

                pq.remove(n);
                n.cost = Math.max(n.cost, curt.cost);
                pq.offer(n);
            }
        }
         
        return nodeMap.get(List.of(grid.length - 1, grid[0].length - 1)).cost;
    }

    public Map<List<Integer>, Node> buildGraph(int[][] grid) {
        Map<List<Integer>, Node> nodeMap = new HashMap<>();
        
        // create nodes
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                nodeMap.put(List.of(i, j), new Node(i, j, grid[i][j]));
            }
        }

        // connect
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                Node curt = nodeMap.get(List.of(i, j));
                for (int[] dir : DIRECTIONS) {
                    int ni = i + dir[0];
                    int nj = j + dir[1];
                    if (!inBounds(grid, ni, nj)) {
                        continue;
                    }

                    Node neighbor = nodeMap.get(List.of(ni, nj));
                    curt.neighbors.add(neighbor);
                }
            }
        }

        return nodeMap;
    }

    private class Node {
        private final int x;
        private final int y;
        private final List<Node> neighbors = new ArrayList<>();
        private int cost;
        private Node(int x, int y, int cost) {
            this.x = x;
            this.y = y;
            this.cost = cost;
        }
    }
    
    private boolean inBounds(int[][] grid, int i, int j) {
        return i >= 0 && i < grid.length && j >= 0 && j < grid[0].length;
    }
}
