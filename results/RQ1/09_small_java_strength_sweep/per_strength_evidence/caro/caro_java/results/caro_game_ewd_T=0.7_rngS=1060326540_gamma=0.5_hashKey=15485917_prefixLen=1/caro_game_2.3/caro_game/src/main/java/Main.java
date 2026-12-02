public class Main {

    public static void main(String[] args) {
        // No-op demonstration; may run a simple setup and teardown
        CaroGame game = new CaroGame(10);
        game.play(0, 0);
        game.play(1, 0);
        game.play(0, 1);
        game.play(1, 1);
        game.play(0, 2);
        game.play(1, 2);
        game.play(0, 3);
        game.play(1, 3);
        game.play(0, 4);
        game.reset();
    }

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

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        private void checkWin(int row, int col) {
            if (checkDirection(row, col, 0, 1) ||  // Horizontal
                checkDirection(row, col, 1, 0) ||  // Vertical
                checkDirection(row, col, 1, 1) ||  // Diagonal \
                checkDirection(row, col, 1, -1)) { // Diagonal /
                winner = currentPlayer;
                return;
            }
            if (history == size * size) {
                draw = true;
            }
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            char player = board[row][col];
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + i * dRow;
                int c = col + i * dCol;
                if (r < 0 || r >= size || c < 0 || c >= size) {
                    continue;
                }
                if (board[r][c] == player) {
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

        private boolean isGameOver() {
            return winner != null || draw;
        }
    }
}