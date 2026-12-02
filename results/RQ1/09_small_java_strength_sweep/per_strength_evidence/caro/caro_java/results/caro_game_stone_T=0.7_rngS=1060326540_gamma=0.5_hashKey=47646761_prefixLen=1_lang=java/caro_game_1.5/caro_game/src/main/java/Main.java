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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
                draw = false;
            } else if (isDraw()) {
                draw = true;
                winner = null;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return winner == null && history == size * size;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Row or column index is out of bounds.");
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

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 1, 0) || // horizontal
                   checkDirection(row, col, 0, 1) || // vertical
                   checkDirection(row, col, 1, 1) || // diagonal /
                   checkDirection(row, col, 1, -1);  // diagonal \
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            int count = 1;
            for (int i = 1; i < 5; i++) {
                int r = row + dRow * i;
                int c = col + dCol * i;
                if (r < 0 || r >= size || c < 0 || c >= size || board[r][c] != currentPlayer) {
                    break;
                }
                count++;
            }
            for (int i = 1; i < 5; i++) {
                int r = row - dRow * i;
                int c = col - dCol * i;
                if (r < 0 || r >= size || c < 0 || c >= size || board[r][c] != currentPlayer) {
                    break;
                }
                count++;
            }
            return count >= 5;
        }
    }
}