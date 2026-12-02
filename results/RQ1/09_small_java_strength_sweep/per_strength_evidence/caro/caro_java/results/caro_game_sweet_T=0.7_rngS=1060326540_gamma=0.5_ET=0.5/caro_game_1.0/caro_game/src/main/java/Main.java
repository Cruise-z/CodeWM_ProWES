import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        // No-op demonstration; may run a no-op demonstration; leaves no persistent global state.
    }

    public static class CaroGame {
        private int size;
        private char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be at least 1");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                Arrays.fill(row, ' ');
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
            if (winner != null || draw || row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            checkWin(row, col);
            if (winner == null) {
                checkDraw();
            }
            if (winner == null && !draw) {
                togglePlayer();
            }
            return true;
        }

        private void checkWin(int row, int col) {
            if (checkDirection(row, col, 0, 1) ||  // Horizontal
                checkDirection(row, col, 1, 0) ||  // Vertical
                checkDirection(row, col, 1, 1) ||  // Diagonal \
                checkDirection(row, col, 1, -1)) { // Diagonal /
                winner = currentPlayer;
            }
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + i * deltaRow;
                int c = col + i * deltaCol;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                    count++;
                    if (count == 5) {
                        return true;
                    }
                } else {
                    count = 0;
                }
            }
            return false;
        }

        private void checkDraw() {
            if (historySize == size * size) {
                draw = true;
            }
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
                throw new IndexOutOfBoundsException("Row and column must be within board size");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (char[] row : board) {
                Arrays.fill(row, ' ');
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            historySize = 0;
        }
    }
}