class Solution {
    public List<List<String>> solveNQueens(int n) {
        // sanity check
        List<List<String>> result = new ArrayList<>();
        if (n <= 0) {
            return result;
        }

        // search
        search(new boolean[n][n], 0, new boolean[n], new HashSet<>(), new HashSet<>(), result);
        return result;
    }

    // board[i][j] indicates whether quene queen is placed at the cell
    private void search(boolean[][] board, int i, boolean[] columnOccupied, Set<Integer> diagonalOccupied, Set<Integer> reverseDiagonalOccupied, List<List<String>> result) {
        // termination check
        int n = board.length;
        if (i >= n) {
            result.add(serializeBoard(board));
            return;
        }

        // place queen on the current row
        // continue search
        for (int j = 0; j < n; j++) {
            if (isColumnOccupied(j, columnOccupied) || isDiagonalOccupied(i, j, diagonalOccupied) || isReverseDiagonalOccupied(i, j, reverseDiagonalOccupied)) {
                continue;
            }

            board[i][j] = true;
            columnOccupied[j] = true;
            diagonalOccupied.add(i - j);
            reverseDiagonalOccupied.add(i + j);
            search(board, i + 1, columnOccupied, diagonalOccupied, reverseDiagonalOccupied, result);
            diagonalOccupied.remove(i - j);
            reverseDiagonalOccupied.remove(i + j);
            columnOccupied[j] = false;
            board[i][j] = false;
        }
    }

    // diagonal with this direction \
    // b = x - y, diagonalOccupied is of size (2n - 1), [-(n - 1), n-1]
    private boolean isDiagonalOccupied(int i, int j, Set<Integer> diagonalOccupied) {
        return diagonalOccupied.contains(i - j);
    }

    // diagonal with this direction /
    // b = x + y, diagonalOccupied is of size (2n - 1), [0, 2n - 2]
    private boolean isReverseDiagonalOccupied(int i, int j, Set<Integer> reverseDiagonalOccupied) {
        return reverseDiagonalOccupied.contains(i + j);
    }

    private boolean isColumnOccupied(int j, boolean[] columnOccupied) {
        return columnOccupied[j];
    }
    
    private List<String> serializeBoard(boolean[][] board) {
        List<String> result = new ArrayList<>();
        for (boolean[] row : board) {
            StringBuilder sb = new StringBuilder();
            for (boolean hasQueen : row) {
                if (hasQueen) {
                    sb.append('Q');
                } else {
                    sb.append('.');
                }
            }
            result.add(sb.toString());
        }
        return result;
    }
}
