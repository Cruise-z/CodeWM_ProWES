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
            } else if (isBoardFull()) {
                draw = true;
            } else {
                togglePlayer();
            }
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

        // Private helper methods
        private void togglePlayer() {
            currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
        }

        private boolean checkWin(int row, int col) {
            // Check horizontal win
            if (checkLine(row, col, 0, 1) ||
                // Check vertical win
                checkLine(row, col, 1, 0) ||
                // Check diagonal win (top-left to bottom-right)
                checkLine(row, col, 1, 1) ||
                // Check diagonal win (top-right to bottom-left)
                checkLine(row, col, 1, -1)) {
                return true;
            }
            return false;
        }

        private boolean checkLine(int row, int col, int deltaRow, int deltaCol) {
            int count = 1; // Count the initial move
            // Check in one direction
            for (int i = 1; i < 5; i++) {
                int newRow = row + i * deltaRow;
                int newCol = col + i * deltaCol;
                if (isValidCell(newRow, newCol) && board[newRow][newCol] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            // Check in the opposite direction
            for (int i = 1; i < 5; i++) {
                int newRow = row - i * deltaRow;
                int newCol = col - i * deltaCol;
                if (isValidCell(newRow, newCol) && board[newRow][newCol] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            return count >= 5;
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

    // Main entry point
    public static void main(String[] args) {
        // No-op demonstration; can be expanded later if needed
    }
}