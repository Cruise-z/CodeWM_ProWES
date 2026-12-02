public class Main {

    public static void main(String[] args) {
        // No-op demonstration; leaves no persistent global state.
    }

    public static class CaroGame {
        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int history;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0.");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            this.currentPlayer = 'X';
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
            if (row < 0 || row >= size || col < 0 || col >= size || winner != null || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWin(row, col);
            if (winner == null && isDraw()) {
                this.draw = true;
            }
            if (winner == null) {
                togglePlayer();
            }
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return history == size * size;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Invalid board coordinates.");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
        }

        public void reset() {
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.history = 0;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        private void checkWin(int row, int col) {
            if (checkDirection(row, col, 1, 0) ||  // Horizontal
                checkDirection(row, col, 0, 1) ||  // Vertical
                checkDirection(row, col, 1, 1) ||  // Diagonal /
                checkDirection(row, col, 1, -1)) { // Diagonal \
                this.winner = currentPlayer;
            }
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            int count = 1;
            for (int i = 1; i < 5; i++) {
                int r = row + i * deltaRow;
                int c = col + i * deltaCol;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            for (int i = 1; i < 5; i++) {
                int r = row - i * deltaRow;
                int c = col - i * deltaCol;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            return count >= 5;
        }
    }
}