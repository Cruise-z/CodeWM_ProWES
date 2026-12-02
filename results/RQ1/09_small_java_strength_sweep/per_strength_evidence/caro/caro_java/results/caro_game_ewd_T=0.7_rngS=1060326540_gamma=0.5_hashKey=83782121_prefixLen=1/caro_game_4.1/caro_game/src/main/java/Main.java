import java.util.Arrays;

class Main {

    public static void main(String[] args) {
        // No-op demonstration
    }

    public static class CaroGame {
        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Size must be greater than 0.");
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            checkForWinner(row, col);
            if (winner == null && isDraw()) {
                this.draw = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return historySize == size * size && winner == null;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException();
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

        private void checkForWinner(int row, int col) {
            if (checkWinningCondition(board, row, col, 0, 1)  // Horizontal check
                    || checkWinningCondition(board, row, col, 1, 0)  // Vertical check
                    || checkWinningCondition(board, row, col, 1, 1)  // Diagonal check \
                    || checkWinningCondition(board, row, col, 1, -1)) { // Anti-diagonal check /
                winner = currentPlayer;
            }
        }

        private boolean checkWinningCondition(char[][] board, int startX, int startY, int dx, int dy) {
            char player = currentPlayer;
            for (int i = -4; i <= 0; i++) {  // Allow starting check up to 4 steps before
                if (isWithinBoundsAndEquals(startX + i * dx, startY + i * dy, player)
                    && isWithinBoundsAndEquals(startX + (i + 1) * dx, startY + (i + 1) * dy, player)
                    && isWithinBoundsAndEquals(startX + (i + 2) * dx, startY + (i + 2) * dy, player)
                    && isWithinBoundsAndEquals(startX + (i + 3) * dx, startY + (i + 3) * dy, player)
                    && isWithinBoundsAndEquals(startX + (i + 4) * dx, startY + (i + 4) * dy, player)) {
                    return true;
                }
            }
            return false;
        }

        private boolean isWithinBoundsAndEquals(int x, int y, char player) {
            return x >= 0 && x < size && y >= 0 && y < size && board[x][y] == player;
        }
    }
}