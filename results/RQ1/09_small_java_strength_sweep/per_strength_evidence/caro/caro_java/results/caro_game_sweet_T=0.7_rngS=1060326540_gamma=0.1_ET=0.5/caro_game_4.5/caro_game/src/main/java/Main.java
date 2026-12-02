
public class Main {

    public static void main(String[] args) {
        // No-op demonstration; may expand later to additional debugging or test features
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
            if (winner != null || draw) {
                return false;
            }
            if (row < 0 || row >= size || col < 0 || col >= size) {
                return false;
            }
            if (board[row][col] != ' ') {
                return false;
            }

            board[row][col] = currentPlayer;
            history++;
            checkWin(row, col);
            if (winner == null && history == size * size) {
                draw = true;
            }

            if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }

            return true;
        }

        private void checkWin(int row, int col) {
            char player = board[row][col];
            for (int r = Math.max(0, row - 4); r <= Math.min(size - 5, row); r++) {
                if (board[r][col] == player && board[r + 1][col] == player && board[r + 2][col] == player &&
                    board[r + 3][col] == player && board[r + 4][col] == player) {
                    winner = player;
                    return;
                }
            }

            for (int c = Math.max(0, col - 4); c <= Math.min(size - 5, col); c++) {
                if (board[row][c] == player && board[row][c + 1] == player && board[row][c + 2] == player &&
                    board[row][c + 3] == player && board[row][c + 4] == player) {
                    winner = player;
                    return;
                }
            }

            for (int r = Math.max(0, row - 4), c = Math.max(0, col - 4); r <= Math.min(size - 5, row) && c <= Math.min(size - 5, col); r++, c++) {
                if (board[r][c] == player && board[r + 1][c + 1] == player && board[r + 2][c + 2] == player &&
                    board[r + 3][c + 3] == player && board[r + 4][c + 4] == player) {
                    winner = player;
                    return;
                }
            }

            for (int r = Math.min(size - 1, row + 4), c = Math.max(0, col - 4); r >= Math.max(4, row) && c <= Math.min(size - 5, col); r--, c++) {
                if (board[r][c] == player && board[r - 1][c + 1] == player && board[r - 2][c + 2] == player &&
                    board[r - 3][c + 3] == player && board[r - 4][c + 4] == player) {
                    winner = player;
                    return;
                }
            }
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Row and column indices must be within the board size");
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
    }
}