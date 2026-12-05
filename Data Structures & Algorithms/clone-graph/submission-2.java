/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    // time: O(V + E)
    // space: O(V + E)
    public Node cloneGraph(Node node) {
        // sanity check
        if (node == null) {
            return null;
        }

        // clone when traversing the graph
        return clone(node, new HashMap<>(), new HashSet<>());
    }

    private Node clone(Node node, Map<Node, Node> cloneMap, Set<Node> visited) {
        // terminiation check
        if (node == null) {
            return null;
        }
        if (visited.contains(node)) {
            return getClonedNode(node, cloneMap);
        }

        // mark visited
        visited.add(node);

        // get cloned node
        Node cNode = getClonedNode(node, cloneMap);

        // connect cloned node with neighbors
        for (Node neighbor : node.neighbors) {
            cNode.neighbors.add(clone(neighbor, cloneMap, visited));
        }

        return cNode;
    }

    private Node getClonedNode(Node n, Map<Node, Node> cloneMap) {
        Node cn = cloneMap.get(n);
        if (cn == null) {
            cn = new Node(n.val);
            cloneMap.put(n, cn);
        }
        return cn;
    }
}