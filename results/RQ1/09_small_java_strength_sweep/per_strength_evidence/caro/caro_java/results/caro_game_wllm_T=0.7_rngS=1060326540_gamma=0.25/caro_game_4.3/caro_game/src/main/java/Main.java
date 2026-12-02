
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
            return winner != null || isBoardFull();
        }

        private boolean isBoardFull() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (board[i][j] == EMPTY_CELL) {
                        return false;
                    }
                }
            }
            draw = true;
            return true;
        }

        private void checkForWinner(int row, int col) {
            char player = board[row][col];
            if (
                checkDirection(row, col, 1, 0) || // Horizontal check
                checkDirection(row, col, 0, 1) || // Vertical check
                checkDirection(row, col, 1, 1) || // Diagonal down-right check
                checkDirection(row, col, 1, -1))  // Diagonal down-left check
            {
                this.winner = player;
            }
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            char player = board[row][col];
            for (int offset = -(WIN_CONDITION - 1); offset <= WIN_CONDITION - 1; offset++) {
                int r = row + offset * deltaRow;
                int c = col + offset * deltaCol;
                int count = 0;
                while (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == player) {
                    r += deltaRow;
                    c += deltaCol;
                    count++;
                    if (count >= WIN_CONDITION) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void togglePlayer() {
            if (!isGameOver()) {
                currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
            }
        }
    }
}