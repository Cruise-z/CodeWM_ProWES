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
            checkForWinner(row, col);
            if (!isDraw && winner == null) {
                currentPlayer = (currentPlayer == SYMBOL_X) ? SYMBOL_O : SYMBOL_X;
            }
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return !isEmptyBoard() && winner == null && isBoardFull();
        }

        public char getCell(int row, int col) {
            if (row >= size || row < 0 || col >= size || col < 0) {
                throw new IndexOutOfBoundsException();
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

        private boolean isEmptyBoard() {
            return historySize == 0;
        }

        private boolean isBoardFull() {
            return historySize == size * size;
        }

        private boolean isTerminal() {
            return winner != null || isDraw;
        }

        private void checkForWinner(int row, int col) {
            if (checkWinningSequence(row, col, 1, 0) // Horizontal
                    || checkWinningSequence(row, col, 0, 1) // Vertical
                    || checkWinningSequence(row, col, 1, 1) // Diagonal /
                    || checkWinningSequence(row, col, -1, 1)) { // Diagonal \
                winner = currentPlayer;
            } else {
                draw = isDraw();
            }
        }

        private boolean checkWinningSequence(int row, int col, int dRow, int dCol) {
            char symbol = currentPlayer;
            for (int i = -WINNING_STONES + 1; i < WINNING_STONES; ++i) {
                if (isWinningSequenceStart(row, col, dRow, dCol, i) && isWinningSequence(row, col, dRow, dCol, i, symbol)) {
                    return true;
                }
            }
            return false;
        }

        private boolean isWinningSequenceStart(int row, int col, int dRow, int dCol, int shift) {
            return inBounds(row + dRow * (shift - 1), col + dCol * (shift - 1));
        }

        private boolean isWinningSequence(int row, int col, int dRow, int dCol, int shift, char symbol) {
            for (int i = shift; i < shift + WINNING_STONES; ++i) {
                if (!inBounds(row + dRow * i, col + dCol * i) || board[row + dRow * i][col + dCol * i] != symbol) {
                    return false;
                }
            }
            return true;
        }

        private boolean inBounds(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size;
        }
    }

    public static void main(String[] args) {
        // No-op demonstration
    }
}