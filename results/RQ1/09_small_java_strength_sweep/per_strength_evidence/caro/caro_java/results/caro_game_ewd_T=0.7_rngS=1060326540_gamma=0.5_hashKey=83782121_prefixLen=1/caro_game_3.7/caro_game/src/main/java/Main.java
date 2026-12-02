import java.util.Arrays;

public class Main {

    public static class CaroGame {
        private static final int MIN_SIZE = 1;
        private static final char SYMBOL_X = 'X';
        private static final char SYMBOL_O = 'O';
        private static final char EMPTY_CELL = ' ';
        private static final int WINNING_STONES = 5;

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
            this.currentPlayer = SYMBOL_X;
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
            if (row >= size || row < 0 || col >= size || col < 0 || board[row][col] != EMPTY_CELL || isTerminal()) {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            checkWin(row, col);
            if (!isTerminal()) {
                currentPlayer = (currentPlayer == SYMBOL_X) ? SYMBOL_O : SYMBOL_X;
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
            if (row >= size || row < 0 || col >= size || col < 0) {
                throw new IndexOutOfBoundsException("Cell indices are out of bounds");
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
            currentPlayer = SYMBOL_X;
            winner = null;
            draw = false;
            historySize = 0;
        }

        private boolean isTerminal() {
            return winner != null || draw;
        }

        private void checkWin(int row, int col) {
            if (checkDirections(row, col)) {
                winner = currentPlayer;
            } else if (historySize == size * size) {
                draw = true;
            }
        }

        private boolean checkDirections(int row, int col) {
            return checkDirection(row, col, 0, 1) // horizontal
                    || checkDirection(row, col, 1, 0) // vertical
                    || checkDirection(row, col, 1, 1) // diagonal \
                    || checkDirection(row, col, 1, -1); // diagonal /
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            for (int i = -WINNING_STONES + 1; i < WINNING_STONES; ++i) {
                if (checkAlignedStones(row, col, deltaRow, deltaCol, i)) {
                    return true;
                }
            }
            return false;
        }

        private boolean checkAlignedStones(int row, int col, int deltaRow, int deltaCol, int shift) {
            for (int i = 0; i < WINNING_STONES; ++i) {
                int r = row + shift * deltaRow + i * deltaRow;
                int c = col + shift * deltaCol + i * deltaCol;
                if (r < 0 || c < 0 || r >= size || c >= size || board[r][c] != currentPlayer) {
                    return false;
                }
            }
            return true;
        }
    }

    public static void main(String[] args) {
        // No-operation entry point
    }
}