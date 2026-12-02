public class Main {

    public static void main(String[] args) {
        // No-op demonstration; can be expanded for future enhancements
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
            char symbol = board[row][col];
            // Check horizontal
            if (checkLine(row, col, 0, 1, symbol)) return;
            // Check vertical
            if (checkLine(row, col, 1, 0, symbol)) return;
            // Check diagonal /
            if (checkLine(row, col, -1, 1, symbol)) return;
            // Check diagonal \
            if (checkLine(row, col, 1, 1, symbol)) return;
        }

        private boolean checkLine(int row, int col, int dRow, int dCol, char symbol) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + i * dRow;
                int c = col + i * dCol;
                if (r < 0 || r >= size || c < 0 || c >= size || board[r][c] != symbol) {
                    count = 0;
                } else {
                    count++;
                    if (count == 5) {
                        winner = symbol;
                        return true;
                    }
                }
            }
            return false;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Row and column must be within board bounds.");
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