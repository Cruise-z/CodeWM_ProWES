
public class Main {

    public static void main(String[] args) {
        // No-op demonstration or entry point; leaves no persistent global state.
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
            if (row < 0 || col < 0 || row >= size || col >= size || board[row][col] != ' ' || winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
                return true;
            }
            if (isBoardFull()) {
                draw = true;
                return true;
            }
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            return true;
        }

        private boolean checkWin(int row, int col) {
            // Check horizontally
            if (checkDirection(row, col, 0, 1)) return true;
            // Check vertically
            if (checkDirection(row, col, 1, 0)) return true;
            // Check diagonally (left-top to right-bottom)
            if (checkDirection(row, col, 1, 1)) return true;
            // Check diagonally (right-top to left-bottom)
            if (checkDirection(row, col, 1, -1)) return true;
            return false;
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            int count = 1; // Start with the current move

            // Count towards the end direction
            for (int i = 1; i < 5; i++) {
                int r = row + deltaRow * i;
                int c = col + deltaCol * i;
                if (r < 0 || c < 0 || r >= size || c >= size || board[r][c] != currentPlayer) break;
                count++;
            }

            // Count towards the start direction
            for (int i = 1; i < 5; i++) {
                int r = row - deltaRow * i;
                int c = col - deltaCol * i;
                if (r < 0 || c < 0 || r >= size || c >= size || board[r][c] != currentPlayer) break;
                count++;
            }

            return count >= 5;
        }

        private boolean isBoardFull() {
            for (char[] row : board) {
                for (char cell : row) {
                    if (cell == ' ') return false;
                }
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
            if (row < 0 || col < 0 || row >= size || col >= size) {
                throw new IndexOutOfBoundsException("Invalid row or column index");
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