import java.util.Arrays;

class Main {

    public static void main(String[] args) {
        // No-op demonstration entry point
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
                throw new IllegalArgumentException("Size must be greater than 0.");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                Arrays.fill(row, ' ');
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            checkWin(row, col);
            checkDraw();
            if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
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
                throw new IndexOutOfBoundsException("Cell coordinates out of bounds.");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (char[] row : board) {
                Arrays.fill(row, ' ');
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            historySize = 0;
        }

        private void checkWin(int row, int col) {
            if (checkDirection(row, col, 1, 0)  // Horizontal check
                    || checkDirection(row, col, 0, 1)  // Vertical check
                    || checkDirection(row, col, 1, 1)  // Diagonal check \
                    || checkDirection(row, col, 1, -1)) { // Anti-diagonal check /
                winner = currentPlayer;
            }
        }

        private boolean checkDirection(int row, int col, int dr, int dc) {
            final int requiredCount = 5;
            char playerSymbol = currentPlayer;
            int count = 1;  // Count the starting piece itself
            for (int i = 1; ; i++) {
                if (row + i * dr < 0 || row + i * dr >= size || col + i * dc < 0 || col + i * dc >= size
                        || board[row + i * dr][col + i * dc] != playerSymbol) {
                    break;
                }
                count++;
                if (count == requiredCount) {
                    return true;
                }
            }
            for (int i = -1; ; i--) {
                if (row + i * dr < 0 || row + i * dr >= size || col + i * dc < 0 || col + i * dc >= size
                        || board[row + i * dr][col + i * dc] != playerSymbol) {
                    break;
                }
                count++;
                if (count == requiredCount) {
                    return true;
                }
            }
            return false;
        }

        private void checkDraw() {
            if (historySize == size * size && winner == null) {
                draw = true;
            }
        }
    }
}