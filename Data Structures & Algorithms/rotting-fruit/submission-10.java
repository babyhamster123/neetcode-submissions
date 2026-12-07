class Solution {
    private final static int[][] directions = {{1, 0},{-1, 0},{0, 1},{0, -1}};

    // time: O(mn)
    // time: O(mn)
    public int orangesRotting(int[][] grid) {
        // sanity check
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return -1;
        }

        // use BFS to search from the rotten fruits to all the fresh ones and return the max distance
        Deque<List<Integer>> dq = new ArrayDeque<>();
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int freshCount = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 2) {
                    visited[i][j] = true;
                    dq.offerLast(List.of(i, j)); } else if (grid[i][j] == 1) {
                    freshCount++;
                }
            }
        }
        
        return search(grid, dq, visited, freshCount);
    }

    private int search(int[][] grid, Deque<List<Integer>> dq, boolean[][] visited, int freshCount) {
        int distance = 0;
        int maxDist = 0;
        while (!dq.isEmpty() && freshCount > 0) {
            int size = dq.size();
            distance++;
            for (int k = 0; k < size; k++) {
                List<Integer> cell = dq.pollFirst();
                int i = cell.get(0);
                int j = cell.get(1);
                for (int[] dir : directions) {
                    int ni = i + dir[0];
                    int nj = j + dir[1];
                    if (!inBounds(grid, ni, nj) || visited[ni][nj] || grid[ni][nj] != 1) {
                        continue;
                    }

                    // process and mark visited
                    maxDist = distance;
                    freshCount--;
                    visited[ni][nj] = true;

                    // enqueue
                    dq.offerLast(List.of(ni, nj));
                }
            }
        }
        return freshCount == 0 ? maxDist : -1;
    }
    
    private boolean inBounds(int[][] grid, int i , int j) {
        return i >= 0 && i < grid.length && j >= 0 && j < grid[0].length;
    }
}
