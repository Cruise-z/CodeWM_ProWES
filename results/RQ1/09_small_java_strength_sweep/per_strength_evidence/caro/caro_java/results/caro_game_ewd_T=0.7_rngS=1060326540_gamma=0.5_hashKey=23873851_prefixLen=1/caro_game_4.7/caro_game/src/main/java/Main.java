public class Main {

    static void main(String[] args) {
        // No-op demonstration
    }

    public static class CaroGame {
        // Constants
        private static final char EMPTY_CELL = ' ';
        private static final char PLAYER_X = 'X';
        private static final char PLAYER_O = 'O';
        
        // State variables
        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

        // Constructor
        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0");
            }

            this.size = size;
            this.board = new char[size][size];
            this.currentPlayer = PLAYER_X;
            this.winner = null;
            this.draw = false;
            this.historySize = 0;
            initializeBoard();
        }

        // Initialize board to all spaces
        private void initializeBoard() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = EMPTY_CELL;
                }
            }
        }

        // Public API methods
        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size || winner != null) {
                return false;
            }

            if (board[row][col] != EMPTY_CELL) {
                return false;
            }

            board[row][col] = currentPlayer;
            historySize++;
            
            if (checkWin(row, col, currentPlayer)) {
                this.winner = currentPlayer;
            } else if (isBoardFull()) {
                this.draw = true;
            } else {
                toggleCurrentPlayer();
            }

            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException();
            }

            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            this.winner = null;
            this.draw = false;
            this.currentPlayer = PLAYER_X;
            this.historySize = 0;
            initializeBoard();
        }

        // Private helper methods
        // Check win conditions for the current move
        private boolean checkWin(int row, int col, char player) {
            return checkLine(row, col, 0, 1, player) ||    // Check horizontal line
                   checkLine(row, col, 1, 0, player) ||    // Check vertical line
                   checkLine(row, col, -1, -1, player) ||  // Check diagonal \
                   checkLine(row, col, -1, 1, player);     // Check diagonal /
        }

        // Check lines in all four directions for five-in-a-row
        private boolean checkLine(int startX, int startY, int dRow, int dCol, char player) {
            int count = 0;
            int x = startX, y = startY;

            // Count consecutive pieces along the direction (dRow, dCol)
            while (x >= 0 && y >= 0 && x < size && y < size && board[x][y] == player) {
                count++;
                x += dRow;
                y += dCol;
            }

            return count >= 5;
        }

        // Check if the board is full (no empty cells)
        private boolean isBoardFull() {
            return historySize == size * size;
        }

        // Alternate between players after each move
        private void toggleCurrentPlayer() {
            currentPlayer = (currentPlayer == PLAYER_X ? PLAYER_O : PLAYER_X);
        }
    }
}