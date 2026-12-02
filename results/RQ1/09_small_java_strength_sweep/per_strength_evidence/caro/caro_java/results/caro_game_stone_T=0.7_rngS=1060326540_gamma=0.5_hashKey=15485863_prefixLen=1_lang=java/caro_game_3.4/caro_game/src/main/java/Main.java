// src/main/java/Main.java

public class Main {

    public static void main(String[] args) {
        // Entry point for the application, can be used for no-op demonstration
        // Example:
        // CaroGame game = new CaroGame(10);
        // game.play(0, 0);
        // game.play(1, 0);
        // ... (more plays)
    }

    public static class CaroGame {
        private int size;
        private char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be at least 1");
            }
            this.size = size;
            this.board = new char[size][size];
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
            }
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.historySize = 0;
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
            historySize++;
            checkWin(row, col);
            if (winner == null && historySize == size * size) {
                draw = true;
            }
            if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private void checkWin(int lastRow, int lastCol) {
            char player = board[lastRow][lastCol];

            // Check horizontal
            if (checkLine(lastRow, lastCol, 0, 1)) return;

            // Check vertical
            if (checkLine(lastRow, lastCol, 1, 0)) return;

            // Check diagonal /
            if (checkLine(lastRow, lastCol, 1, -1)) return;

            // Check diagonal \
            if (checkLine(lastRow, lastCol, 1, 1));
        }

        private boolean checkLine(int row, int col, int rowInc, int colInc) {
            int count = 0;
            char player = board[row][col];
            for (int r = row, c = col; r >= 0 && c >= 0 && r < size && c < size && board[r][c] == player; r += -rowInc, c += -colInc) {
                count++;
            }
            for (int r = row + rowInc, c = col + colInc; r >= 0 && c >= 0 && r < size && c < size && board[r][c] == player; r += rowInc, c += colInc) {
                count++;
            }
            if (count >= 5) {
                winner = player;
                return true;
            }
            return false;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || col < 0 || row >= size || col >= size) {
                throw new IndexOutOfBoundsException("Row or column index out of bounds");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            historySize = 0;
        }
    }
}