
public class Main {

    public static void main(String[] args) {
        // Entry point; no-op demonstration.
        // This method is intended to run without side effects or user interactions.
        // It may perform a minimal demonstration of the CaroGame rules.
        CaroGame caroGame = new CaroGame(3);
        caroGame.play(0, 0);
        caroGame.play(0, 1);
        caroGame.play(1, 0);
        caroGame.play(1, 1);
        caroGame.play(2, 0);
        System.out.println("Winner: " + caroGame.getWinner()); // Expected output: Winner: X
    }

    public static class CaroGame {
        private static final char PLAYER_X = 'X';
        private static final char PLAYER_O = 'O';
        private static final char EMPTY = ' ';
        private static final int WIN_CONDITION = 5;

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
            board = new char[size][size];
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = EMPTY;
                }
            }
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            historySize = 0;
        }

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || col < 0 || row >= size || col >= size || winner != null) {
                return false;
            }
            if (board[row][col] != EMPTY) {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (isWinningMove(row, col) || isDraw()) {
                return true;
            }
            currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
            return true;
        }

        private boolean isWinningMove(int row, int col) {
            if (isWinningDirection(row, col, 1, 0)) return true;  // vertical
            if (isWinningDirection(row, col, 0, 1)) return true;  // horizontal
            if (isWinningDirection(row, col, 1, 1)) return true;  // diagonal down
            if (isWinningDirection(row, col, 1, -1)) return true;  // diagonal up
            return false;
        }

        private boolean isWinningDirection(int row, int col, int deltaRow, int deltaCol) {
            int count = 0;
            for (int i = -WIN_CONDITION + 1; i < WIN_CONDITION; i++) {
                int r = row + i * deltaRow;
                int c = col + i * deltaCol;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                    count++;
                    if (count >= WIN_CONDITION) {
                        winner = currentPlayer;
                        return true;
                    }
                } else {
                    count = 0;
                }
            }
            return false;
        }

        private boolean isDraw() {
            if (historySize < size * size) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (board[i][j] == EMPTY) {
                        return false;
                    }
                }
            }
            draw = true;
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || col < 0 || row >= size || col >= size) {
                throw new IndexOutOfBoundsException("Invalid row or column index");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = EMPTY;
                }
            }
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            historySize = 0;
        }
    }
}