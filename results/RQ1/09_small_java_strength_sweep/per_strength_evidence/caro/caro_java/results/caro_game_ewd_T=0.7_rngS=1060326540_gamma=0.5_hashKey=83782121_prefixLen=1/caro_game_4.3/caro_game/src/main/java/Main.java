import java.util.Arrays;

public class Main {

    public static class CaroGame {
        private static final char EMPTY = ' ';
        private static final char PLAYER_X = 'X';
        private static final char PLAYER_O = 'O';

        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Size must be greater than 0");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                Arrays.fill(row, EMPTY);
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
            if (winner != null || draw) {
                return false;
            }
            if (row >= 0 && row < size && col >= 0 && col < size && board[row][col] == EMPTY) {
                board[row][col] = currentPlayer;
                historySize++;
                checkForWinner(row, col);
                if (winner == null) {
                    checkForDraw();
                }
                if (winner == null) {
                    currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
                }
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
            if (row >= 0 && row < size && col >= 0 && col < size) {
                return board[row][col];
            } else {
                throw new IndexOutOfBoundsException("Invalid cell coordinates (" + row + ", " + col + ")");
            }
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (char[] row : board) {
                Arrays.fill(row, EMPTY);
            }
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            historySize = 0;
        }

        private void checkForWinner(int row, int col) {
            if (checkWinningCondition(board, row, col, 1, 0) ||
                checkWinningCondition(board, row, col, 0, 1) ||
                checkWinningCondition(board, row, col, 1, 1) ||
                checkWinningCondition(board, row, col, 1, -1)) {
                winner = currentPlayer;
            }
        }

        private boolean checkWinningCondition(char[][] board, int startX, int startY, int deltaX, int deltaY) {
            final int COUNT_FOR_WIN = 5;
            char player = board[startX][startY];
            for (int i = -COUNT_FOR_WIN + 1; i < COUNT_FOR_WIN; ++i) {
                boolean inBoundsAndAligned = true;
                for (int k = 0; k < COUNT_FOR_WIN && inBoundsAndAligned; ++k) {
                    int currX = startX + i * deltaX + k * deltaX;
                    int currY = startY + i * deltaY + k * deltaY;
                    if (currX >= 0 && currX < size && currY >= 0 && currY < size && board[currX][currY] == player) {
                        if (k == COUNT_FOR_WIN - 1) {
                            return true;
                        }
                    } else {
                        inBoundsAndAligned = false;
                    }
                }
            }
            return false;
        }

        private void checkForDraw() {
            if (historySize == size * size && winner == null) {
                draw = true;
            }
        }
    }

    public static void main(String[] args) {
        // No-op demonstration
    }
}