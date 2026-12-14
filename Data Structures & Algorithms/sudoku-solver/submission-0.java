class Solution {
    public void solveSudoku(char[][] board) {
        // sanity check
        if (board == null || board.length != 9 || board[0].length != 9) {
            return;
        }

        Set<Character>[] rowSets = new Set[9];
        Set<Character>[] colSets = new Set[9];
        Set<Character>[] subBoxSets = new Set[9];
        initializeSets(board, rowSets, colSets, subBoxSets);

        // solveSudoku
        boolean isSolved = solveSudoku(board, 0, 0, rowSets, colSets, subBoxSets);
    }

    private void initializeSets(char[][] board, Set<Character>[] rowSets, Set<Character>[] colSets, Set<Character>[] subBoxSets) {
        // Create an empty set for every row, column, and box.
        // Create an empty set for every row, column, and box.
        for (int i = 0; i < 9; i++) {
            rowSets[i] = new HashSet<>();
            colSets[i] = new HashSet<>();
            subBoxSets[i] = new HashSet<>();
        }

        // Record the digits already present on the board.
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char c = board[i][j];
                if (c == '.') {
                    continue;
                }

                int boxIndex = getBoxIndex(i, j);
                rowSets[i].add(c);
                colSets[j].add(c);
                subBoxSets[boxIndex].add(c);
            }
        }
    }

    // return whether the remaining board are solvable
    private boolean solveSudoku(char[][] board, int i, int j, Set<Character>[] rowSets, Set<Character>[] colSets, Set<Character>[] subBoxSets) {
        // sanity check
        if (i >= board.length || j >= board[0].length) {
            return true;
        }

        char c = board[i][j];
        Cell nextCell = nextCell(i, j);
        int nextI = nextCell.i;
        int nextJ = nextCell.j;
        // current cell is already filled with number
        if (c != '.') {
            return solveSudoku(board, nextI, nextJ, rowSets, colSets, subBoxSets);
        }

        // current cell is empty, try fill with number
        for (int k = 1; k < 10; k++) {
            char candidate = (char) ('0' + k);
            boolean isValid = isValidCell(candidate, i, j, rowSets, colSets, subBoxSets);
            if (!isValid) {
                continue;
            }

            board[i][j] = candidate;
            rowSets[i].add(candidate);
            colSets[j].add(candidate);
            subBoxSets[getBoxIndex(i, j)].add(candidate);
            boolean isSolved = solveSudoku(board, nextI, nextJ, rowSets, colSets, subBoxSets);
            if (isSolved) {
                return true;
            }
            board[i][j] = '.';
            rowSets[i].remove(candidate);
            colSets[j].remove(candidate);
            subBoxSets[getBoxIndex(i, j)].remove(candidate);
        }

        // not solvable 
        return false;
    }

    private int getBoxIndex(int i, int j) {
        return (i / 3) * 3 + (j / 3);
    }

    private Cell nextCell(int i, int j) {
        if (j < 8) {
            j++;
            return new Cell(i, j);
        }

        i++;
        return new Cell(i, 0);
    }

    private class Cell {
        private int i;
        private int j;

        private Cell(int i, int j) {
            this.i = i;
            this.j = j;
        }
    }

    private boolean isValidCell(char candidate, int i, int j, Set<Character>[] rowSets, Set<Character>[] colSets, Set<Character>[] subBoxSets) {
        char c = candidate;
        if (c == '.') {
            return true;
        }

        // check row
        if (rowSets[i].contains(c)) {
            return false;
        }

        // check column
        if (colSets[j].contains(c)) {
            return false;
        }

        // check sub box
        if (subBoxSets[getBoxIndex(i, j)].contains(c)) {
            return false;
        }

        return true;
    }
}
