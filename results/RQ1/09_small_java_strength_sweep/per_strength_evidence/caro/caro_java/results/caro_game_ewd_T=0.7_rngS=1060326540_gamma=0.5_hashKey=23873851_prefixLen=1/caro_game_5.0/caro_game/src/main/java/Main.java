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
            if (row < 0 || row >= size || col < 0 || col >= size) {
                return false;
            }

            if (board[row][col] != EMPTY_CELL) {
                return false;
            }

            if (winner != null) {
                return false;
            }

            board[row][col] = currentPlayer;
            historySize++;
            
            if (checkWin(row, col, currentPlayer)) {
                winner = currentPlayer;
            } else if (isBoardFull()) {
                draw = true;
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
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            historySize = 0;
            initializeBoard();
        }

        // Private helper methods
        private void toggleCurrentPlayer() {
            currentPlayer = (currentPlayer == PLAYER_X ? PLAYER_O : PLAYER_X);
        }

        private boolean isBoardFull() {
            return historySize == size * size;
        }

        // Check win conditions
        private boolean checkWin(int rowStart, int colStart, char symbol) {
            return checkLineWin(rowStart, colStart, symbol, 0, 1) || // Check vertical
                   checkLineWin(rowStart, colStart, symbol, 1, 0) || // Check horizontal
                   checkLineWin(rowStart, colStart, symbol, -1, -1) || // Check diagonal \
                   checkLineWin(rowStart, colStart, symbol, -1, 1);   // Check diagonal /
        }

        // Helper method to count consecutive symbols along a line
        private boolean checkLineWin(int rowStart, int colStart, char symbol, int dRow, int dCol) {
            int count = 0;
            int r = rowStart;
            int c = colStart;

            // Count forward in line
            while (r >= 0 && c >= 0 && r < size && c < size && board[r][c] == symbol) {
                count += (board[r][c] == symbol ? 1 : 0);
                r += dRow;
                c += dCol;
            }

            r = rowStart - dRow;
            c = colStart - dCol;
            // Count backwards in line
            while (r >= 0 && c >= 0 && r < size && c < size && board[r][c] == symbol && !(r == rowStart && c == colStart)) {
                count += (board[r][c] == symbol ? 1 : 0);
                r -= dRow;
                c -= dCol;
            }

            return count >= 5; 
        }
    }
}