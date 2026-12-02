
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
            checkWin(row, col);
            checkDraw();
            if (!isGameOver()) {
                togglePlayer();
            }
            return true;
        }

        private boolean isGameOver() {
            return winner != null || draw;
        }

        private void checkWin(int row, int col) {
            char player = board[row][col];
            if (checkDirection(row, col, 1, 0) || checkDirection(row, col, 0, 1) ||
                checkDirection(row, col, 1, 1) || checkDirection(row, col, 1, -1)) {
                winner = Character.valueOf(player);
            }
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            char player = board[row][col];
            int count = 0;
            for (int i = 0; i < WIN_CONDITION; i++) {
                int newRow = row + i * deltaRow;
                int newCol = col + i * deltaCol;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != player) {
                    break;
                }
                count++;
            }
            for (int i = 1; i < WIN_CONDITION; i++) {
                int newRow = row - i * deltaRow;
                int newCol = col - i * deltaCol;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != player) {
                    break;
                }
                count++;
            }
            return count >= WIN_CONDITION;
        }

        private void checkDraw() {
            if (history == size * size && winner == null) {
                draw = true;
            }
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
                throw new IndexOutOfBoundsException("Invalid row or column index");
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