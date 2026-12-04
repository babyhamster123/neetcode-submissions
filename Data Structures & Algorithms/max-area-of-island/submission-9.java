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
                    max = Math.max(max, getArea(grid, i, j, visited));
                }
            }
        }

        return max;
    }

    // getArea will mark the whole island visited and return the area
    private int getArea(int[][] grid, int i, int j, boolean[][] visited) {
        // santity check
        if (!inBounds(grid, i, j) || visited[i][j] || grid[i][j] != 1) {
            return 0;
        }

        visited[i][j] = true;

        // check left
        int left = getArea(grid, i, j - 1, visited);
        // check right
        int right = getArea(grid, i, j + 1, visited);
        // check up
        int up = getArea(grid, i - 1, j, visited);
        // check down
        int down = getArea(grid, i + 1, j, visited);
        return 1 + left + right + up + down;
    }

    private boolean inBounds(int[][] grid, int i, int j) {
        return i >= 0 && i < grid.length && j >= 0 && j < grid[0].length;
    }
}
