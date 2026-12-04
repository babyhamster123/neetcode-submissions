class Solution {
    // time: O(n * m)
    // space: O(n * m)
    public int maxAreaOfIsland(int[][] grid) {
        // sanity check
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }

        // traverse
        int max = 0;
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (visited[i][j]) {
                    continue;
                }
        
                boolean isLand = grid[i][j] == 1;
                if (isLand) {
                    int[] count = new int[1];
                    search(grid, i, j, visited, count);
                    max = Math.max(max, count[0]);
                }
            }
        }

        return max;
    }

    // search will mark the whole island visited
    private void search(int[][] grid, int i, int j, boolean[][] visited, int[] count) {
        // santity check
        if (!inBounds(grid, i, j) || visited[i][j] || grid[i][j] != 1) {
            return;
        }

        visited[i][j] = true;
        count[0]++;

        // check left
        search(grid, i, j - 1, visited, count);
        // check right
        search(grid, i, j + 1, visited, count);
        // check up
        search(grid, i - 1, j, visited, count);
        // check down
        search(grid, i + 1, j, visited, count);
    }

    private boolean inBounds(int[][] grid, int i, int j) {
        return i >= 0 && i < grid.length && j >= 0 && j < grid[0].length;
    }
}
