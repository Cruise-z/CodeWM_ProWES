// src/main/java/Main.java

public class Main {

    public static void main(String[] args) {
        // Entry point for the application, can be used for no-op demonstration
        // Example:
        // CaroGame game = new CaroGame(10);
        // game.play(0, 0);
    }

    public static class CaroGame {
        private int size;
        private char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int history;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be at least 1x1");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.history = 0;
        }

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || col < 0 || row >= size || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWinner(row, col);
            checkDraw();
            if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private void checkWinner(int lastRow, int lastCol) {
            if (checkLine(lastRow, lastCol, 0, 1) ||  // Horizontal
                checkLine(lastRow, lastCol, 1, 0) ||  // Vertical
                checkLine(lastRow, lastCol, 1, 1) ||  // Diagonal /
                checkLine(lastRow, lastCol, 1, -1)) {   // Diagonal \
                winner = currentPlayer;
            }
        }

        private boolean checkLine(int lastRow, int lastCol, int rowDelta, int colDelta) {
            int count = 0;
            for (int r = lastRow - 4 * rowDelta, c = lastCol - 4 * colDelta; r < size && c < size; r += rowDelta, c += colDelta) {
                if (r >= 0 && c >= 0 && board[r][c] == board[lastRow][lastCol]) {
                    if (++count == 5) {
                        return true;
                    }
                } else {
                    count = 0;
                }
            }
            return false;
        }

        private void checkDraw() {
            if (history == size * size) {
                draw = true;
            }
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || col < 0 || row >= size || col >= size) {
                throw new IndexOutOfBoundsException("Coordinates out of board range");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
        }

        public void reset() {
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            history = 0;
        }
    }
}