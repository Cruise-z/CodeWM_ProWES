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
            // Check horizontal
            if (checkLine(row, col, 0, 1)) return true;
            // Check vertical
            if (checkLine(row, col, 1, 0)) return true;
            // Check diagonal /
            if (checkLine(row, col, -1, 1)) return true;
            // Check diagonal \
            if (checkLine(row, col, 1, 1)) return true;
            return false;
        }

        private boolean checkLine(int row, int col, int deltaRow, int deltaCol) {
            int count = 1; // Starting with the current cell
            for (int d = 1; d < 5; d++) {
                int newRow = row + deltaRow * d;
                int newCol = col + deltaCol * d;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != currentPlayer) break;
                count++;
            }
            for (int d = 1; d < 5; d++) {
                int newRow = row - deltaRow * d;
                int newCol = col - deltaCol * d;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != currentPlayer) break;
                count++;
            }
            return count >= 5;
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

    // Runtime entrypoint with no side effects
    public static void main(String[] args) {
        // No-op demonstration, may be extended for testing purposes
    }
}