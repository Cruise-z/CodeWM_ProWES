public class Main {

    public static void main(String[] args) {
        // No-op demonstration; can be extended for debugging or future enhancements.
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
                throw new IllegalArgumentException("Board size must be at least 1.");
            }
            this.size = size;
            this.board = new char[size][size];
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWin(row, col);
            checkDraw();
            if (winner == null && !draw) {
                togglePlayer();
            }
            return true;
        }

        private void checkWin(int row, int col) {
            if (checkDirection(row, col, 0, 1) || checkDirection(row, col, 1, 0) ||
                checkDirection(row, col, 1, 1) || checkDirection(row, col, 1, -1)) {
                winner = currentPlayer;
            }
        }

        private boolean checkDirection(int row, int col, int dr, int dc) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + i * dr;
                int c = col + i * dc;
                if (r < 0 || r >= size || c < 0 || c >= size || board[r][c] != currentPlayer) {
                    count = 0;
                } else {
                    count++;
                    if (count == 5) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void checkDraw() {
            if (history == size * size && winner == null) {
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
                throw new IndexOutOfBoundsException("Row or column index out of bounds");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
        }

        public void reset() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            history = 0;
        }
    }
}