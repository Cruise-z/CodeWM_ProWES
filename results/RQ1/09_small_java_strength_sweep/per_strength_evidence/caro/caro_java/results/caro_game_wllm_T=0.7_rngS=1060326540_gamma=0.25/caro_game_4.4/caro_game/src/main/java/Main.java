
public class Main {

    public static void main(String[] args) {
        // No-op demonstration
    }

    public static class CaroGame {
        private static final int MIN_SIZE = 1;
        private static final int WIN_CONDITION = 5;
        private static final char PLAYER_X = 'X';
        private static final char PLAYER_O = 'O';
        private static final char EMPTY_CELL = ' ';

        private int size;
        private char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int history;

        public CaroGame(int size) {
            if (size < MIN_SIZE) {
                throw new IllegalArgumentException("Board size must be at least 1");
            }
            this.size = size;
            this.board = new char[size][size];
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = EMPTY_CELL;
                }
            }
            this.currentPlayer = PLAYER_X;
            this.winner = null;
            this.draw = false;
            this.history = 0;
        }

        public int getSize() {
            return this.size;
        }

        public char getCurrentPlayer() {
            return this.currentPlayer;
        }

        public boolean play(int row, int col) {
            if (isGameOver() || row < 0 || row >= size || col < 0 || col >= size || board[row][col] != EMPTY_CELL) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkForWinner(row, col);
            togglePlayer();
            return true;
        }

        public Character getWinner() {
            return this.winner;
        }

        public boolean isDraw() {
            return this.draw && winner == null;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Invalid cell indices: row=" + row + ", col=" + col);
            }
            return this.board[row][col];
        }

        public int getHistorySize() {
            return this.history;
        }

        public void reset() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = EMPTY_CELL;
                }
            }
            this.currentPlayer = PLAYER_X;
            this.winner = null;
            this.draw = false;
            this.history = 0;
        }

        private boolean isGameOver() {
            return this.winner != null || isBoardFull();
        }

        private boolean isBoardFull() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (board[i][j] == EMPTY_CELL) {
                        return false;
                    }
                }
            }
            this.draw = true;
            return true;
        }

        private void togglePlayer() {
            if (!isGameOver()) {
                this.currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
            }
        }

        private void checkForWinner(int row, int col) {
            char player = this.getCell(row, col);
            for (int dx = -1; dx <= 1; dx++) {
                for (int dy = -1; dy <= 1; dy++) {
                    if (dx == 0 && dy == 0) continue; // Skip the center case (no change)
                    checkDirection(row, col, dx, dy, player);
                    if (this.getWinner() != null) return;
                }
            }
        }

        private void checkDirection(int row, int col, int dr, int dc, char player) {
            int count = 1;
            for (int offset = 1; offset <= WIN_CONDITION - 1; offset++) {
                int newRow = row + offset * dr;
                int newCol = col + offset * dc;
                if (isInBounds(newRow, newCol) && board[newRow][newCol] == player) {
                    count++;
                    if (count >= WIN_CONDITION) {
                        this.winner = this.getCellValue(newRow, newCol);
                        return;
                    }
                } else {
                    break;
                }
            }
        }

        private boolean isInBounds(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size;
        }

        private char getCellValue(int row, int col) {
            return board[row][col];
        }
    }
}