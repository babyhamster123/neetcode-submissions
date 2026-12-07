class Solution {
    public void islandsAndTreasure(int[][] grid) {
        // sanity check
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return;
        }

        // BSF traverse from treasures(dest) to lands(source)
        // search sources
        Deque<List<Integer>> dq = new ArrayDeque<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] != 0) {
                    continue;
                }
                
                dq.offerLast(List.of(i, j));
            }
        }

        // traverse
        search(grid, dq);
    }

    // traverse from the current treasure cell and update the land cells with shorest distance
    private void search(int[][] grid, Deque<List<Integer>> dq) {
        int distance = 0;
        while (!dq.isEmpty()) {
            int size = dq.size();
            for (int k = 0; k < size; k++) {
                List<Integer> cell = dq.pollFirst();
                int i = cell.get(0);
                int j = cell.get(1);
                if (!inBounds(grid, i, j)) {
                    continue;
                }
                if (grid[i][j] == 0) {
                   if (distance != 0) { // not src, skip
                        continue;
                   }
                } else if (grid[i][j] == -1) { // skip water
                    continue;
                } else if (grid[i][j] != Integer.MAX_VALUE) { // land but visited
                    continue;
                }

                // update distance
                grid[i][j] = Math.min(grid[i][j], distance);

                // search up
                dq.offerLast(List.of(i - 1, j));
                // search down
                dq.offerLast(List.of(i + 1, j));
                // search left
                dq.offerLast(List.of(i, j - 1));
                // search right
                dq.offerLast(List.of(i, j + 1));
            }
            distance++;
        }
    }

    private boolean inBounds(int[][] grid, int i, int j) {
        return i < grid.length && i >= 0 && j < grid[0].length && j >= 0;
    }
}
