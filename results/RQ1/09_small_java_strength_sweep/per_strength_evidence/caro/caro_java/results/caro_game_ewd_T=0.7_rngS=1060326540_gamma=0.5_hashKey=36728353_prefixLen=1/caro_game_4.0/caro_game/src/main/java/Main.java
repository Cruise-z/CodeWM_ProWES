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
         * @return The symbol 'X' or 'O' indicating the current player.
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
         */
        public boolean play(int row, int col) {
            if (!isValidMove(row, col)) {
                return false;
            }

            board[row][col] = currentPlayer;
            ++historySize;
            if (hasWon(row, col)) {
                winner = currentPlayer;
            } else if (isBoardFull()) {
                draw = true;
            } else {
                togglePlayer();
            }

            return true;
        }

        /**
         * Returns the winner if the game has ended with a winner.
         * 
         * @return The symbol 'X' or 'O' if a winner exists; otherwise, null.
         */
        public Character getWinner() {
            return winner;
        }

        /**
         * Checks if the game has ended in a draw.
         * 
         * @return true if the board is full and there is no winner, false otherwise.
         */
        public boolean isDraw() {
            return draw && winner == null;
        }

        /**
         * Returns the symbol at the specified board cell.
         * 
         * @param row The row coordinate.
         * @param col The column coordinate.
         * @return The symbol 'X', 'O', or ' ' (space) at the specified coordinates.
         * @throws IndexOutOfBoundsException if the row or col is outside the board dimensions.
         */
        public char getCell(int row, int col) {
            if (!isValidPosition(row, col)) {
                throw new IndexOutOfBoundsException(String.format("Position (%d, %d) is out of bounds.", row, col));
            }
            return board[row][col];
        }

        /**
         * Returns the count of successful moves made since the last reset.
         * 
         * @return The size of the move history.
         */
        public int getHistorySize() {
            return historySize;
        }

        /**
         * Resets the game to its initial state.
         * 
         * The board becomes empty, and the current player is set to 'X'.
         * The history size and any winner information are reset.
         */
        public void reset() {
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.historySize = 0;

            for (int row = 0; row < size; ++row) {
                for (int col = 0; col < size; ++col) {
                    board[row][col] = ' ';
                }
            }
        }

        /**
         * Checks if the specified move is valid within the board rules.
         * 
         * A move is valid if the position is within the board and the cell is empty.
         * 
         * @param row The row coordinate.
         * @param col The column coordinate.
         * @return true if the move is valid, false otherwise.
         */
        private boolean isValidMove(int row, int col) {
            return isValidPosition(row, col) && board[row][col] == ' ' && winner == null;
        }

        /**
         * Checks if the specified coordinates are within the board dimensions.
         * 
         * @param row The row coordinate.
         * @param col The column coordinate.
         * @return true if the position is valid, false otherwise.
         */
        private boolean isValidPosition(int row, int col) {
            return row >= 0 && col >= 0 && row < size && col < size;
        }

        /**
         * Checks if the board is completely filled with moves.
         * 
         * @return true if the board is full, false otherwise.
         */
        private boolean isBoardFull() {
            for (int row = 0; row < size; ++row) {
                for (int col = 0; col < size; ++col) {
                    if (board[row][col] == ' ') {
                        return false;
                    }
                }
            }
            return true;
        }

        /**
         * Checks if the player who last moved has won the game.
         * 
         * A win is determined by having 5 of the player's symbols in a horizontal,
         * vertical, or diagonal line starting from the specified coordinates.
         * 
         * @param row The row coordinate of the last move.
         * @param col The column coordinate of the last move.
         * @return true if the player has won, false otherwise.
         */
        private boolean hasWon(int row, int col) {
            if (countInDirection(row, col, 0, 1) == 5 ||  // Check horizontal
                countInDirection(row, col, 1, 0) == 5 ||  // Check vertical
                countInDirection(row, col, -1, 1) == 5 || // Check diagonal (\)
                countInDirection(row, col, -1, -1) == 5) {  // Check diagonal (/)
                return true;
            }
            return false;
        }

        /**
         * Counts the number of consecutive symbols in the specified direction from the
         * starting point.
         * 
         * The direction is determined by the deltaRow and deltaCol parameters, where a
         * value of 0 means no change in that dimension.
         * 
         * @param startRow    The starting row coordinate.
         * @param startCol    The starting column coordinate.
         * @param deltaRow    The change in row (0 for no change, -1 for upwards).
         * @param deltaCol    The change in column (0 for no change, -1 for leftwards).
         * @return The number of consecutive symbols in the specified direction.
         */
        private int countInDirection(int startRow, int startCol, int deltaRow, int deltaCol) {
            if (!isValidPosition(startRow, startCol) || board[startRow][startCol] == ' ') {
                return 0;
            }

            final char symbolToCount = board[startRow][startCol];
            int count = 0;

            for (int step = 0; step < 5; ++step) {
                int checkRow = startRow + (deltaRow * step);
                int checkCol = startCol + (deltaCol * step);
                if (!isValidPosition(checkRow, checkCol) || board[checkRow][checkCol] != symbolToCount) {
                    break;
                }
                count++;
            }

            return count;
        }

        /**
         * Alternates the current player from 'X' to 'O' or vice versa.
         * 
         * The toggle happens only if the current player is either 'X' or 'O'.
         * The toggle operation ensures the turn alternates between players.
         */
        private void togglePlayer() {
            if (currentPlayer == 'X') {
                currentPlayer = 'O';
            } else if (currentPlayer == 'O') {
                currentPlayer = 'X';
            } else {
                throw new IllegalStateException("Unexpected player: " + currentPlayer);
            }
        }
    }
}