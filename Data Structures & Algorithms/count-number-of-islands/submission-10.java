class Solution {
    public int numIslands(char[][] grid) {
        // sanity check
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        // create union find
        UnionFind uf = new UnionFind();

        // traverse the grid
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                boolean isLand = (grid[i][j] == '1');
                if (!isLand) {
                    continue;
                }

                List<Integer> curtCell = List.of(i, j);
                uf.add(curtCell);

                // check left to union 
                if (j - 1 >= 0 && grid[i][j - 1] == '1') {
                    uf.union(List.of(i, j - 1), curtCell);
                }

                // check up to union 
                if (i - 1 >= 0 && grid[i - 1][j] == '1') {
                    uf.union(List.of(i - 1, j), curtCell);
                }
            }
        }

        return uf.getCount();
    }

    // a basic implimentation with room to optimize
    private class UnionFind {
        private final Map<List<Integer>, List<Integer>> parentMap = new HashMap<>();
        private int count;

        private void union(List<Integer> a, List<Integer> b) {
            List<Integer> rootA = find(a);
            List<Integer> rootB = find(b);
            // return if element not found or already unioned
            if (rootA == null || rootB == null || rootA.equals(rootB)) {
                return;
            }

            parentMap.put(rootA, rootB);
            count--;
        }

        // find the root or return null if element does not exits in the class
        private List<Integer> find(List<Integer> a) {
            // sanity check
            if (a == null) {
                return null;
            }
            List<Integer> p = parentMap.get(a);
            if (p == null) { // element not found
                return null;
            }

            // root found
            if (p.equals(a)) {
                return p;
            }

            return find(p);
        }

        private int getCount() {
            return count;
        }

        private void add(List<Integer> a) {
            // santiy check
            if (parentMap.containsKey(a)) {
                return;
            }

            parentMap.put(a, a);
            count++;
        }
    }
}
