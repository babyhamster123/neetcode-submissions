class Solution {
    
    private final static int[][] DIRECTIONS = {{1, 0},{-1, 0},{0, 1},{0, -1}};

    // time: O(mn)
    // space: O(mn)
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        // sanity check
        List<List<Integer>> result = new ArrayList<>();
        if (heights == null || heights.length == 0 || heights[0].length == 0) {
            return result;
        }

        // search with DFS
        boolean[][] pacificReachable = new boolean[heights.length][heights[0].length];
        boolean[][] atlanticReachable = new boolean[heights.length][heights[0].length];
        for (int i = 0; i < heights.length; i++) {
            for (int j = 0; j < heights[0].length; j++) {
                if (i == 0 || j == 0) {
                    search(heights, i, j, pacificReachable);
                } 
                if (i == heights.length - 1 || j == heights[0].length - 1) {
                    search(heights, i, j, atlanticReachable);
                }
            }
        }

        // add cells to result
        for (int i = 0; i < heights.length; i++) {
            for (int j = 0; j < heights[0].length; j++) {
                if (pacificReachable[i][j] && atlanticReachable[i][j]) {
                    result.add(List.of(i, j));
                }
            }
        }
        return result;
    }

    // fill water with the current cell and then fill water to neighbors recursivley
    // reachable keeps track of the water filled lands globally
    private void search(int[][] heights, int i, int j, boolean[][] reachable) {
        // termination check
        if (reachable[i][j]) {
            return;
        }

        // fill water with current cell
        reachable[i][j] = true;

        // search neighbors
        for (int[] dir : DIRECTIONS) {
            int ni = i + dir[0];
            int nj = j + dir[1];
            if (!inBounds(heights, ni, nj) || heights[i][j] > heights[ni][nj]) {
                continue;
            }
            search(heights, ni, nj, reachable);
        }
    }

    private boolean inBounds(int[][] board, int i, int j) {
        return i >= 0 && i < board.length && j >= 0 && j < board[0].length;
    }
}
