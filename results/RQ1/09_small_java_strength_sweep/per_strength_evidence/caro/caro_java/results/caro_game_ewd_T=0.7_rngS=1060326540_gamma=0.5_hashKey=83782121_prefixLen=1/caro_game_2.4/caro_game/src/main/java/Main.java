import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        // No-op demonstration; may contain future setup code
    }

    public static class CaroGame {
        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                Arrays.fill(row, ' ');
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            checkWin(row, col);
            if (winner == null && isDraw()) {
                draw = true;
            } else if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return historySize == size * size && winner == null;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Invalid board coordinates");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (char[] row : board) {
                Arrays.fill(row, ' ');
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            historySize = 0;
        }

        private void checkWin(int row, int col) {
            if (checkDirection(row, col, 1, 0) ||  // Horizontal
                checkDirection(row, col, 0, 1) ||  // Vertical
                checkDirection(row, col, 1, 1) ||  // Diagonal /
                checkDirection(row, col, 1, -1)) { // Diagonal \
                winner = currentPlayer;
            }
        }

        private boolean checkDirection(int row, int col, int dr, int dc) {
            char player = board[row][col];
            int count = 1;  // Count the starting piece

            // Check in the forward direction
            for (int i = 1; i < 5; i++) {
                int newRow = row + dr * i;
                int newCol = col + dc * i;
                if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == player) {
                    count++;
                } else {
                    break;
                }
            }

            // Check in the backward direction
            for (int i = 1; i < 5; i++) {
                int newRow = row - dr * i;
                int newCol = col - dc * i;
                if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == player) {
                    count++;
                } else {
                    break;
                }
            }

            return count >= 5;
        }
    }
}