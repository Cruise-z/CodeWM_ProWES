public class Main {

    public static void main(String[] args) {
        // No-op demonstration; can be extended for debugging if needed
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWinner(row, col);
            checkDraw();
            if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private void checkWinner(int lastRow, int lastCol) {
            int count = 0;

            // Check horizontal
            count = checkDirection(lastRow, lastCol, 0, 1) + checkDirection(lastRow, lastCol, 0, -1) + 1;
            if (count >= 5) {
                winner = currentPlayer;
                return;
            }

            // Check vertical
            count = checkDirection(lastRow, lastCol, 1, 0) + checkDirection(lastRow, lastCol, -1, 0) + 1;
            if (count >= 5) {
                winner = currentPlayer;
                return;
            }

            // Check diagonal /
            count = checkDirection(lastRow, lastCol, -1, 1) + checkDirection(lastRow, lastCol, 1, -1) + 1;
            if (count >= 5) {
                winner = currentPlayer;
                return;
            }

            // Check diagonal \
            count = checkDirection(lastRow, lastCol, -1, -1) + checkDirection(lastRow, lastCol, 1, 1) + 1;
            if (count >= 5) {
                winner = currentPlayer;
                return;
            }
        }

        private int checkDirection(int row, int col, int rowDelta, int colDelta) {
            int count = 0;
            while (true) {
                row += rowDelta;
                col += colDelta;
                if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != currentPlayer) {
                    break;
                }
                count++;
            }
            return count;
        }

        private void checkDraw() {
            if (history == size * size) {
                draw = true;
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