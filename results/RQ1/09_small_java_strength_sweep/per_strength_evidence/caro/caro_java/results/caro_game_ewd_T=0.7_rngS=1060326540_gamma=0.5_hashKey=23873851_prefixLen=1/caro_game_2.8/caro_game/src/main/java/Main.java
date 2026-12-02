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
                throw new IllegalArgumentException("Board size must be greater than 0");
            }
            this.size = size;
            this.board = new char[size][size];
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.history = 0;
            initializeBoard();
        }

        private void initializeBoard() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
            }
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

            if (checkWin(row, col)) {
                winner = currentPlayer;
            } else if (checkDraw()) {
                draw = true;
            } else {
                togglePlayer();
            }

            return true;
        }

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 0, 1) || // Horizontal
                   checkDirection(row, col, 1, 0) || // Vertical
                   checkDirection(row, col, 1, 1) || // Diagonal \
                   checkDirection(row, col, -1, 1);   // Diagonal /
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            int count = 0;
            int r, c;

            // Check forward direction
            r = row + dRow;
            c = col + dCol;
            while (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                count++;
                r += dRow;
                c += dCol;
            }

            // Check backward direction
            r = row - dRow;
            c = col - dCol;
            while (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                count++;
                r -= dRow;
                c -= dCol;
            }

            return count >= 5; // Five in a row
        }

        private boolean checkDraw() {
            return history == size * size;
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
                throw new IndexOutOfBoundsException("Cell coordinates are out of bounds");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
        }

        public void reset() {
            initializeBoard();
            currentPlayer = 'X';
            winner = null;
            draw = false;
            history = 0;
        }
    }
}