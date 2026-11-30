class Solution {
    // time: O(n*3^l) where n is # of board cells and l is length of the word
    // space: O(n + l)
    public boolean exist(char[][] board, String word) {
        // sanity check
        if (board == null || board.length == 0 || board[0].length == 0 || word == null || word.isEmpty()) {
            return false;
        }

        // check exist
        boolean[][] visited = new boolean[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (exist(board, i, j, word, 0, visited)) {
                    return true;
                }
            }
        }
        
        return false;
    }

    private boolean exist(char[][] board, int i, int j, String word, int k, boolean[][] visited) {
        // sanity check
        if (k >= word.length()) {
            return true;
        }
        if (isOutOfBounds(board, i, j) || visited[i][j]) {
            return false;
        }

        if (board[i][j] != word.charAt(k)) {
            return false;
        }

        visited[i][j] = true;
        boolean found = 
            exist(board, i - 1, j, word, k + 1, visited) 
            || exist(board, i + 1, j, word, k + 1, visited)
            || exist(board, i, j - 1, word, k + 1, visited)
            || exist(board, i, j + 1, word, k + 1, visited);
        visited[i][j] = false;
        return found;
    }

    private boolean isOutOfBounds(char[][] board, int i, int j) {
        return i < 0 || i >= board.length || j < 0 || j >= board[0].length;
    }
}
