class Solution {
    public void islandsAndTreasure(int[][] grid) {
        // sanity check
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return;
        }

        // traverse from treasure (dest) to lands(source)
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] != 0) {
                    continue;
                }

                search(grid, i, j);
            }
        }
    }

    // traverse from the current treasure cell and update the land cells with shorest distance
    private void search(int[][] grid, int i, int j) {
        Deque<Integer> dq = new ArrayDeque<>();
        dq.offerLast(i);
        dq.offerLast(j);
        int distance = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        while(!dq.isEmpty()) {
            int size = dq.size();
            for (int k = 0; k < size; k = k + 2) {
                int ii = dq.pollFirst();
                int jj = dq.pollFirst();
                if (!inBounds(grid, ii, jj) || visited[ii][jj] ) {
                    continue;
                }
                if (grid[ii][jj] == 0 && distance != 0) { // not src, skip
                    continue;
                }
                if (grid[ii][jj] == -1) { // skip water
                    continue;
                }

                // update distance
                grid[ii][jj] = Math.min(grid[ii][jj], distance);
                visited[ii][jj] = true;

                // search up
                dq.offerLast(ii - 1);
                dq.offerLast(jj);
                // search down
                dq.offerLast(ii + 1);
                dq.offerLast(jj);
                // search left
                dq.offerLast(ii);
                dq.offerLast(jj - 1);
                // search right
                dq.offerLast(ii);
                dq.offerLast(jj + 1);
            }
            distance++;
        }
    }

    private boolean inBounds(int[][] grid, int i, int j) {
        return i < grid.length && i >= 0 && j < grid[0].length && j >= 0;
    }
}
