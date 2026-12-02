
public class Main {

    public static void main(String[] args) {
        // No-op demonstration
    }

    public static class CaroGame {
        private static final int MIN_SIZE = 1;
        private static final int WIN_CONDITION = 5;
        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

        public CaroGame(int size) {
            if (size < MIN_SIZE) {
                throw new IllegalArgumentException("Board size must be at least 1");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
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
            if (isGameOver() || row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
            } else if (isBoardFull()) {
                draw = true;
            } else {
                togglePlayer();
            }
            return true;
        }

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 1, 0) || checkDirection(row, col, 0, 1) ||
                   checkDirection(row, col, 1, 1) || checkDirection(row, col, 1, -1);
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            int count = 1;
            for (int i = 1; i < WIN_CONDITION; i++) {
                int newRow = row + i * deltaRow;
                int newCol = col + i * deltaCol;
                if (isValidPosition(newRow, newCol) && board[newRow][newCol] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            for (int i = 1; i < WIN_CONDITION; i++) {
                int newRow = row - i * deltaRow;
                int newCol = col - i * deltaCol;
                if (isValidPosition(newRow, newCol) && board[newRow][newCol] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            return count >= WIN_CONDITION;
        }

        private boolean isValidPosition(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size;
        }

        private boolean isBoardFull() {
            return historySize == size * size;
        }

        private boolean isGameOver() {
            return winner != null || draw;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Invalid cell coordinates");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            historySize = 0;
        }
    }
}