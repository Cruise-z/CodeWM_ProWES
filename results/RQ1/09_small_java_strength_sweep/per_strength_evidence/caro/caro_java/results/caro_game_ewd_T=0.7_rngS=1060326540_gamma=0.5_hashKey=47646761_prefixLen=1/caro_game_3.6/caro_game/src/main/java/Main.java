
public class Main {

    public static void main(String[] args) {
        // Entry point; no-op demonstration.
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
                throw new IllegalArgumentException("Board size must be greater than 0.");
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
            this.historySize = 0;
        }

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size || winner != null) {
                return false;
            }
            if (board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
                return true;
            }
            if (isDraw()) {
                return true;
            }
            currentPlayer = currentPlayer == 'X' ? 'O' : 'X';
            return true;
        }

        private boolean checkWin(int row, int col) {
            // Check horizontally
            if (checkDirection(row, col, 0, 1)) return true;
            // Check vertically
            if (checkDirection(row, col, 1, 0)) return true;
            // Check diagonally (bottom-left to top-right)
            if (checkDirection(row, col, 1, 1)) return true;
            // Check diagonally (top-left to bottom-right)
            if (checkDirection(row, col, 1, -1)) return true;
            return false;
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            int count = 1; // Start counting with the current move
            for (int i = 1; i < 5; i++) { // Need four more in the same line to win
                int r = row + i * deltaRow;
                int c = col + i * deltaCol;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            for (int i = 1; i < 5; i++) { // Check in the opposite direction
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

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            if (winner != null) {
                return false;
            }
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (board[i][j] == ' ') {
                        return false;
                    }
                }
            }
            draw = true;
            return true;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Invalid cell coordinates.");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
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
            historySize = 0;
        }
    }
}