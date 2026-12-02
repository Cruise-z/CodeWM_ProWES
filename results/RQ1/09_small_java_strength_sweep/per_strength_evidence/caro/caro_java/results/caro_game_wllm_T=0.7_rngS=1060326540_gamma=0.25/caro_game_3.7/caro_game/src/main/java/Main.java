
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
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != EMPTY_CELL || isGameOver()) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkForWinner(row, col);
            if (!isGameOver()) {
                togglePlayer();
            }
            return true;
        }

        private boolean isGameOver() {
            return winner != null || draw;
        }

        private void checkForWinner(int row, int col) {
            if (checkDirection(row, col, 0, 1) || checkDirection(row, col, 1, 0) ||
                checkDirection(row, col, 1, 1) || checkDirection(row, col, 1, -1)) {
                winner = currentPlayer;
            } else if (history == size * size) {
                draw = true;
            }
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            char player = board[row][col];
            for (int offset = -(WIN_CONDITION - 1); offset <= WIN_CONDITION - 1; offset++) {
                int x = row + offset * deltaRow;
                int y = col + offset * deltaCol;
                int count = 0;
                while (x >= 0 && x < size && y >= 0 && y < size && board[x][y] == player) {
                    x += deltaRow;
                    y += deltaCol;
                    count++;
                    if (count == WIN_CONDITION) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Invalid board coordinates");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
        }

        public void reset() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = EMPTY_CELL;
                }
            }
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            history = 0;
        }
    }
}