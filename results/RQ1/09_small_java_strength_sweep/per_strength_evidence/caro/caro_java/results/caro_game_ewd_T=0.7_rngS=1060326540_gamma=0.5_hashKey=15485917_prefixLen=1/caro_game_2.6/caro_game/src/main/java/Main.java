public class Main {

    public static class CaroGame {
        private int size;
        private char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int history;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0");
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
            if (!isValidMove(row, col)) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
                draw = false;
                return true;
            }
            if (isBoardFull()) {
                draw = true;
                winner = null;
                return true;
            }
            togglePlayer();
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
                throw new IndexOutOfBoundsException("Row or column index out of bounds");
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

        private boolean isValidMove(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size && board[row][col] == ' ' && winner == null;
        }

        private boolean checkWin(int row, int col) {
            char player = board[row][col];
            // Check horizontal
            if (checkDirection(row, col, 0, 1, player)) return true; // Horizontal
            if (checkDirection(row, col, 1, 0, player)) return true; // Vertical
            if (checkDirection(row, col, 1, 1, player)) return true; // Diagonal \
            if (checkDirection(row, col, 1, -1, player)) return true; // Diagonal /
            return false;
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol, char player) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + dRow * i;
                int c = col + dCol * i;
                boolean inBounds = (r >= 0) && (r < size) && (c >= 0) && (c < size);
                if (inBounds && board[r][c] == player) {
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

        private boolean isBoardFull() {
            return history == size * size;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }

    public static void main(String[] args) {
        // No-op demonstration entry point
    }
}