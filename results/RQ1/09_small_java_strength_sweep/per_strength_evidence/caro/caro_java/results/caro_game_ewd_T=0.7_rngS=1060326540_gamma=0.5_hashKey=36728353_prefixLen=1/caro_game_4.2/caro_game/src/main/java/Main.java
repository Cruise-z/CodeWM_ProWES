public class Main {

    /**
     * Entry point of the application. This method does nothing and returns immediately.
     */
    public static void main(String[] args) {}

    /**
     * Represents the Caro game with a board, players, and game logic.
     */
    public static class CaroGame {
        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

        /**
         * Constructs a new instance of the Caro game with the specified board size.
         * 
         * @param size The size of the board (number of rows and columns).
         * @throws IllegalArgumentException if the size is less than 1.
         */
        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be at least 1x1.");
            }
            this.size = size;
            this.board = new char[size][size];
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.historySize = 0;

            // Initialize board with spaces
            for (int row = 0; row < size; ++row) {
                for (int col = 0; col < size; ++col) {
                    board[row][col] = ' ';
                }
            }
        }

        /**
         * Returns the size of the board.
         * 
         * @return The size of the board (number of rows or columns).
         */
        public int getSize() {
            return size;
        }

        /**
         * Returns the current player who is to make the next move.
         * 
         * @return The symbol 'X' for the player X, or 'O' for the player O.
         */
        public char getCurrentPlayer() {
            return currentPlayer;
        }

        /**
         * Attempts to place the current player's stone at the specified coordinates.
         * 
         * @param row The row coordinate.
         * @param col The column coordinate.
         * @return true if the move is successful, false otherwise.
         * @throws IllegalArgumentException if the row or column is out of the board limits.
         */
        public boolean play(int row, int col) {
            if (!isValidMove(row, col)) {
                return false;
            }

            // Place stone and update state
            board[row][col] = currentPlayer;
            ++historySize;
            if (!checkTerminalConditions(row, col)) {
                togglePlayer();
            }

            return true;
        }

        private boolean isValidMove(int row, int col) {
            if (winner != null || row >= size || col >= size || row < 0 || col < 0 || board[row][col] != ' ') {
                return false;
            }
            return true;
        }

        private void togglePlayer() {
            if (currentPlayer == 'X') {
                currentPlayer = 'O';
            } else {
                currentPlayer = 'X';
            }
        }

        private boolean checkTerminalConditions(int lastRow, int lastCol) {
            // Check for a winning move along all directions
            if (hasFiveInARow(lastRow, lastCol) ||
                hasFiveInARowVertically(lastRow, lastCol) ||
                hasFiveInARowDiagonal1(lastRow, lastCol) ||
                hasFiveInARowDiagonal2(lastRow, lastCol)) {
                winner = currentPlayer;
                return true;
            }

            // Check for a draw (full board)
            if (historySize == size * size) {
                winner = null;
                draw = true;
            }

            return false;
        }

        private boolean hasFiveInARow(int row, int lastCol) {
            // Check horizontally from the last placed stone's row
            for (int colOffset = 0; colOffset <= size - 5; ++colOffset) {
                if (areCellsSame(row, colOffset, row, colOffset + 4) &&
                    board[row][colOffset] == currentPlayer) {
                    return true;
                }
            }
            return false;
        }

        private boolean hasFiveInARowVertically(int lastRow, col) {
            // Check vertically from the last placed stone's column
            for (int rowOffset = 0; rowOffset <= size - 5; ++rowOffset) {
                if (areCellsSame(rowOffset, col, rowOffset + 4, col) &&
                    board[rowOffset][col] == currentPlayer) {
                    return true;
                }
            }
            return false;
        }

        private boolean hasFiveInARowDiagonal1(int lastRow, int lastCol) {
            // Check diagonal from top-left to bottom-right starting at the last placed stone's row/column
            for (int row = 0; row <= size - 5; ++row) {
                for (int col = 0; col <= size - 5; ++col) {
                    if (areCellsSame(row, col, row + 4, col + 4) &&
                        board[row][col] == currentPlayer) {
                        return true;
                    }
                }
            }
            // Check diagonal containing last placed stone from top-left to bottom-right
            if (areCellsSame(lastRow, Math.min(Math.max(lastRow, lastCol) - Math.min(lastRow, lastCol), 0),
                             Math.min(Math.min(lastRow, lastCol) + size - Math.min(Math.abs(lastRow), Math.abs(lastCol)), size - 1),
                             Math.min(Math.min(lastRow, lastCol) + size - Math.min(Math.abs(lastRow), Math.abs(lastCol)), size - 1)) {
                if (board[lastRow][Math.min(Math.max(lastRow, lastCol) - Math.min(lastRow, lastCol), 0)] == currentPlayer) {
                    return true;
                }
            }
            return false;
        }

        private boolean hasFiveInARowDiagonal2(int lastRow, int lastCol) {
            // Check diagonal from top-right to bottom-left starting at the last placed stone's row/column
            for (int row = 0; row <= size - 5; ++row) {
                for (int col = 4; col <= size - 1; ++col) {
                    if (areCellsSame(row, col, row + 4, col - 4) &&
                            board[row][col] == currentPlayer) {
                        return true;
                    }
                }
            }
            // Check diagonal containing last placed stone from top-right to bottom-left
            if (areCellsSame(lastRow, Math.min(Math.min(lastRow, size - 1 - lastCol) + size - Math.min(Math.abs(lastRow), Math.abs(size - 1 - lastCol)), size - 1),
                             Math.min(Math.min(lastRow, size - 1 - lastCol) + size - Math.min(Math.abs(lastRow), Math.abs(size - 1 - lastCol)), size - 1),
                             Math.min(Math.abs(lastRow) - Math.min(Math.abs(lastRow), Math.abs(size - 1 - lastCol)), 0))) {
                if (board[lastRow][Math.min(Math.abs(lastRow) - Math.min(Math.abs(lastRow), Math.abs(size - 1 - lastCol)), 0)] == currentPlayer) {
                    return true;
                }
            }
            return false;
        }

        private boolean areCellsSame(int row1, int col1, int row2, int col2) {
            if (board[row1][col1] == ' ' || board[row2][col2] == ' ' ||
                board[row1][col1] != board[row2][col2]) {
                return false;
            }
            for (int row = row1; row <= row2; ++row) {
                for (int col = col1; col <= col2; ++col) {
                    if (board[row][col] == ' ' ||
                            board[row][col1] != board[row][col]) {
                        return false;
                    }
                }
            }
            return true;
        }

        /**
         * Returns the winner of the game if a winner exists.
         * 
         * @return The symbol 'X' for the player X, or 'O' for the player O if a winner exists; otherwise, returns null.
         */
        public Character getWinner() {
            return winner;
        }

        /**
         * Checks if the game is in a drawn state.
         * 
         * @return true if the board is full and there is no winner, false otherwise.
         */
        public boolean isDraw() {
            return draw && winner == null;
        }

        /**
         * Returns the content of the specified board cell.
         * 
         * @param row The row coordinate.
         * @param col The column coordinate.
         * @return The content of the specified board cell: 'X', 'O', or ' ' (space).
         * @throws IndexOutOfBoundsException if the row or column is out of the board limits.
         */
        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Coordinates out of the board limits.");
            }
            return board[row][col];
        }

        /**
         * Returns the count of successful moves applied since the last reset.
         * 
         * @return The history size.
         */
        public int getHistorySize() {
            return historySize;
        }

        /**
         * Resets the game to its initial state.
         */
        public void reset() {
            for (int row = 0; row < size; ++row) {
                for (int col = 0; col < size; ++col) {
                    board[row][col] = ' ';
                }
            }
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.historySize = 0;
        }
    }
}