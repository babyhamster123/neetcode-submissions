class Solution {

    private final static int[][] DIRECTIONS = {{1, 0},{-1, 0},{0, 1},{0, -1}};

    // time: O(mn)
    // space: O(mn)
    public void solve(char[][] board) {
        // sanity check
        if (board == null || board.length == 0 || board[0].length == 0) {
            return;
        }

        // use DFS to search from the edges and mark all open O cells
        boolean[][] open = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                char c = board[i][j];
                if (c == 'X') {
                    continue;
                }

                if (i == 0 || j == 0 || i == board.length - 1 || j == board[0].length - 1) {
                    traverse(board, i, j, open);
                }
            }
        }

        // mark the surrounded regions
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                char c = board[i][j];
                if (c == 'X') {
                    continue;
                }
                if (open[i][j]) {
                    continue;
                }
                board[i][j] = 'X';
            }
        }
    }

    // traverse from the src O and mark the connected O cells
    // open tracks the open region globally
    private void traverse(char[][] board, int i, int j, boolean[][] open) {
        // termination check
        if (open[i][j]) {
            return;
        }

        // mark current cell open
        open[i][j] = true;

        // continue search
        for (int[] dir : DIRECTIONS) {
            int ni = i + dir[0];
            int nj = j + dir[1];
            if (!inBounds(board, ni, nj) || board[ni][nj] == 'X') {
                continue;
            }
            traverse(board, ni, nj, open);
        }
    }

    private boolean inBounds(char[][] board, int i, int j) {
        return i >= 0 && i < board.length && j >= 0 && j < board[0].length;
    }
}
