// src/main/java/Main.java

public class Main {

    // Public static nested class representing the Caro game
    public static class CaroGame {
        // Constants
        private static final char PLAYER_X = 'X';
        private static final char PLAYER_O = 'O';
        private static final char EMPTY_CELL = ' ';

        // Game state variables
        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int history;

        // Constructor
        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                java.util.Arrays.fill(row, EMPTY_CELL);
            }
            this.currentPlayer = PLAYER_X;
            this.winner = null;
            this.draw = false;
            this.history = 0;
        }

        // Getters
        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Row or column out of bounds");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
        }

        // Methods
        public boolean play(int row, int col) {
            if (winner != null || draw || row < 0 || row >= size || col < 0 || col >= size || board[row][col] != EMPTY_CELL) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col)) {
                winner = Character.valueOf(currentPlayer);
                return true;
            }
            if (isBoardFull()) {
                draw = true;
                return true;
            }
            currentPlayer = currentPlayer == PLAYER_X ? PLAYER_O : PLAYER_X;
            return true;
        }

        public void reset() {
            for (char[] row : board) {
                java.util.Arrays.fill(row, EMPTY_CELL);
            }
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            history = 0;
        }

        // Helper Methods
        private boolean checkWin(int row, int col) {
            // Check horizontal win
            if (countConsecutive(row, col, 0, 1) >= 5) return true;

            // Check vertical win
            if (countConsecutive(row, col, 1, 0) >= 5) return true;

            // Check diagonal win (top-left to bottom-right)
            if (countConsecutive(row, col, 1, 1) >= 5) return true;

            // Check diagonal win (top-right to bottom-left)
            if (countConsecutive(row, col, 1, -1) >= 5) return true;

            return false;
        }

        private int countConsecutive(int row, int col, int rowInc, int colInc) {
            char player = board[row][col];
            int count = 1;

            // Check in positive direction
            for (int i = 1; i < 5; i++) {
                int newRow = row + rowInc * i;
                int newCol = col + colInc * i;
                if (isValidCell(newRow, newCol) && board[newRow][newCol] == player) {
                    count++;
                } else {
                    break;
                }
            }

            // Check in negative direction
            for (int i = 1; i < 5; i++) {
                int newRow = row - rowInc * i;
                int newCol = col - colInc * i;
                if (isValidCell(newRow, newCol) && board[newRow][newCol] == player) {
                    count++;
                } else {
                    break;
                }
            }

            return count;
        }

        private boolean isValidCell(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size;
        }

        private boolean isBoardFull() {
            for (char[] row : board) {
                for (char cell : row) {
                    if (cell == EMPTY_CELL) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    // Main method
    public static void main(String[] args) {
        // No-op demonstration, may run simple tests
    }
}