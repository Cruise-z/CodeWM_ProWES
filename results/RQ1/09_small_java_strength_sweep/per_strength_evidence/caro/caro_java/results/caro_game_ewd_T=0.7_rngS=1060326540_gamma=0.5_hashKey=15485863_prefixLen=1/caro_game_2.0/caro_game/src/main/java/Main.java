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
            checkWin(row, col);
            checkDraw();
            if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private void checkWin(int row, int col) {
            if (checkLine(row, col, 0, 1) ||  // horizontal
                checkLine(row, col, 1, 0) ||  // vertical
                checkLine(row, col, 1, 1) ||  // diagonal down-right
                checkLine(row, col, 1, -1)) { // diagonal down-left
                winner = currentPlayer;
            }
        }

        private boolean checkLine(int row, int col, int dr, int dc) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + dr * i;
                int c = col + dc * i;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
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

        private void checkDraw() {
            if (history == size * size && winner == null) {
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
    }
}