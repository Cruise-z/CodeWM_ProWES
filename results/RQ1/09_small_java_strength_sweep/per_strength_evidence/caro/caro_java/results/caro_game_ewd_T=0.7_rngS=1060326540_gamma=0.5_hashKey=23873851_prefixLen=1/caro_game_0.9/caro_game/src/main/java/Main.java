public class Main {

    public static void main(String[] args) {
        // No-op demonstration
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
            this.history = 0;
        }

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || isGameOver()) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWin(row, col);
            if (!isGameOver()) {
                togglePlayer();
            }
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Row and column must be within board bounds");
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
            currentPlayer = 'X';
            winner = null;
            draw = false;
            history = 0;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        private boolean isGameOver() {
            return winner != null || draw;
        }

        private void checkWin(int row, int col) {
            if (checkDirection(row, col, 1, 0) || checkDirection(row, col, 0, 1) ||
                checkDirection(row, col, 1, 1) || checkDirection(row, col, 1, -1)) {
                winner = Character.valueOf(currentPlayer);
            } else if (history == size * size) {
                draw = true;
            }
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            int count = 1;
            char player = board[row][col];
            for (int i = 1; i < 5; i++) {
                int r = row + dRow * i;
                int c = col + dCol * i;
                if (r < 0 || r >= size || c < 0 || c >= size || board[r][c] != player) {
                    break;
                }
                count++;
            }
            for (int i = 1; i < 5; i++) {
                int r = row - dRow * i;
                int c = col - dCol * i;
                if (r < 0 || r >= size || c < 0 || c >= size || board[r][c] != player) {
                    break;
                }
                count++;
            }
            return count >= 5;
        }
    }
}