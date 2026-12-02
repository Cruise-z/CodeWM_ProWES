import java.util.Arrays;

public class Main {

    public static class CaroGame {
        private static final int MIN_SIZE = 1;
        private static final char PLAYER_X = 'X';
        private static final char PLAYER_O = 'O';
        private static final char EMPTY_CELL = ' ';
        private static final int WINNING_STREAK = 5;

        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

        public CaroGame(int size) {
            if (size < MIN_SIZE) {
                throw new IllegalArgumentException("Size must be greater than or equal to 1");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                Arrays.fill(row, EMPTY_CELL);
            }
            this.currentPlayer = PLAYER_X;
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != EMPTY_CELL || isTerminal()) {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            checkWin(row, col);
            if (!isTerminal()) {
                currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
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
                throw new IndexOutOfBoundsException("Cell indices out of bounds");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (char[] row : board) {
                Arrays.fill(row, EMPTY_CELL);
            }
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            historySize = 0;
        }

        private boolean isTerminal() {
            return winner != null || draw;
        }

        private void checkWin(int row, int col) {
            if (checkDirection(row, col, 1, 0) ||  // Horizontal
                checkDirection(row, col, 0, 1) ||  // Vertical
                checkDirection(row, col, 1, 1) ||  // Diagonal /
                checkDirection(row, col, 1, -1)) { // Diagonal \
                winner = currentPlayer;
            } else if (historySize == size * size) {
                draw = true;
            }
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            char player = board[row][col];
            int count = 1;  // Count the starting cell
            for (int i = 1; i < WINNING_STREAK; i++) {
                int newRow = row + i * dRow;
                int newCol = col + i * dCol;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != player) {
                    break;
                }
                count++;
            }
            for (int i = -1; i > -WINNING_STREAK; i--) {
                int newRow = row + i * dRow;
                int newCol = col + i * dCol;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != player) {
                    break;
                }
                count++;
            }
            return count >= WINNING_STREAK;
        }
    }

    public static void main(String[] args) {
        // No-op demonstration or initialization code can go here
    }
}