
public class Main {

    public static void main(String[] args) {
        // Entry point; no-op demonstration.
        // This method is intended to run without side effects or user interactions.
        // It may perform a minimal demonstration of the CaroGame rules.
        CaroGame caroGame = new CaroGame(3);
        caroGame.play(0, 0);
        caroGame.play(0, 1);
        caroGame.play(0, 2);
        System.out.println("Current player after moves: " + caroGame.getCurrentPlayer());
    }

    /**
     * CaroGame encapsulates the logic of the Caro (Gomoku-like) game.
     */
    public static class CaroGame {

        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

        /**
         * Constructs a new game with the specified board size.
         * 
         * @param size the size of the board (NxN).
         * @throws IllegalArgumentException if size is less than 1.
         */
        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0.");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.historySize = 0;
        }

        /**
         * Returns the size of the board.
         * 
         * @return the board size.
         */
        public int getSize() {
            return size;
        }

        /**
         * Returns the current player.
         * 
         * @return 'X' or 'O'.
         */
        public char getCurrentPlayer() {
            return currentPlayer;
        }

        /**
         * Plays a move at the specified position.
         * 
         * @param row row index.
         * @param col column index.
         * @return true if the move is valid, false if invalid or if the game is terminal.
         * @throws IndexOutOfBoundsException if row or col is out of bounds.
         */
        public boolean play(int row, int col) {
            if (row < 0 || col < 0 || row >= size || col >= size || winner != null || draw || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (isWinner(row, col)) {
                winner = currentPlayer;
            } else if (isDraw()) {
                this.draw = true;
            } else {
                currentPlayer = currentPlayer == 'X' ? 'O' : 'X';
            }
            return true;
        }

        /**
         * Checks for a winner starting from the specified position.
         * 
         * @param row row index.
         * @param col column index.
         * @return true if the current player has won; otherwise, false.
         * @throws IndexOutOfBoundsException if row or col is out of bounds.
         */
        private boolean isWinner(int row, int col) {
            int consecutiveCount = checkDirections(row, col);
            return consecutiveCount >= 5;
        }

        private int checkDirections(int row, int col) {
            int maxConsecutive = 1; // Start counting at the current move

            // Direction deltas: rowChange and colChange for each direction: vertical, horizontal, diagonals
            int[][] deltas = {{0, 1}, {1, 0}, {1, 1}, {1, -1}}; // east, south, south-east, south-west

            for (int[] delta : deltas) {
                int consecutiveCount = checkOneDirection(row, col, delta[0], delta[1]);
                consecutiveCount += checkOneDirection(row, col, -delta[0], -delta[1]);
                consecutiveCount--;
                if (consecutiveCount > maxConsecutive) {
                    maxConsecutive = consecutiveCount;
                }
            }
            return maxConsecutive;
        }

        private int checkOneDirection(int row, int col, int deltaR, int deltaC) {
            int consecutiveCount = 0;

            for (int i = row, j = col; i >= 0 && i < size && j >= 0 && j < size && board[i][j] == currentPlayer; i += deltaR, j += deltaC) {
                consecutiveCount++;
            }
            return consecutiveCount;
        }

        /**
         * Returns the current winner, if any.
         * 
         * @return 'X', 'O' if there is a winner, null otherwise.
         */
        public Character getWinner() {
            return winner;
        }

        /**
         * Checks for a draw condition (full board without winner).
         * 
         * @return true if board is filled with moves, false if not.
         */
        private boolean isDraw() {
            if (historySize < size * size) return false;
            for (char[] row : board) {
                for (char c : row) {
                    if (c == ' ') {
                        return false;
                    }
                }
            }
            return true;
        }

        /**
         * Checks for a draw condition (full board without winner).
         * 
         * @return true if board is filled with moves, false if not.
         */
        public boolean isDraw() {
            if (historySize < size * size) return false;
            for (char[] row : board) {
                for (char c : row) {
                    if (c == ' ') {
                        return false;
                    }
                }
            }
            return true;
        }

        /**
         * Returns the content of the specified cell on the board.
         * 
         * @param row row index.
         * @param col column index.
         * @return ' ', 'X', or 'O'.
         * @throws IndexOutOfBoundsException if row or col is out of bounds.
         */
        public char getCell(int row, int col) {
            if (row < 0 || col < 0 || row >= size || col >= size) {
                throw new IndexOutOfBoundsException("Coordinates out of board bounds.");
            }
            return board[row][col];
        }

        /**
         * Returns the number of successfully played moves since the last reset.
         * 
         * @return the history count as int.
         */
        public int getHistorySize() {
            return historySize;
        }

        /**
         * Resets the game to initial settings.
         * 
         * Clears the board and resets the current player to 'X',
         * clears any winner or draw conditions, and resets history count.
         * 
         * @return true to confirm reset has taken place, always true here.
         */
        public boolean reset() {
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            historySize = 0;
            return true;
        }
    }
}