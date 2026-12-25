class Solution {
    // time: O(ElogE)
    // space: O(V + E)
    public List<String> findItinerary(List<List<String>> tickets) {
        List<String> itinerary = new ArrayList<>();
        // sanity check
        if (tickets == null || tickets.isEmpty()) {
            return itinerary;
        }
        
        // build graph
        Map<String, Node> nodeMap = buildGraph(tickets);

        // traverse with DFS
        Node src = nodeMap.get("JFK");
        traverse(src, itinerary);
        Collections.reverse(itinerary);
        
        return itinerary;
    }

    private void traverse(Node src, List<String> itinerary) {
        // search next neighbor: neighbors is sorted reversly
        while (!src.neighbors.isEmpty()) {
            Node next = src.neighbors.removeLast();
            traverse(next, itinerary);
        }

        // add src
        itinerary.add(src.name);
    }

    private Map<String, Node> buildGraph(List<List<String>> tickets) {
        Map<String, Node> nodeMap = new HashMap<>();
        for (List<String> t : tickets) {
            Node from = getNode(t.get(0), nodeMap);
            Node to = getNode(t.get(1), nodeMap);
            from.neighbors.add(to);
        }

        // reverse sort neighbors
        for (Node n : nodeMap.values()) {
            n.neighbors.sort((a, b) -> b.name.compareTo(a.name));
        }

        return nodeMap;
    }

    private Node getNode(String name, Map<String, Node> nodeMap) {
        Node n = nodeMap.get(name);
        if (n == null) {
            n = new Node(name);
            nodeMap.put(name, n);
        }
        return n;
    }
    
    private class Node {
        private final String name;
        private final List<Node> neighbors = new ArrayList<>(); 
        private Node (String name) {
            this.name = name;
        }
    }
}
