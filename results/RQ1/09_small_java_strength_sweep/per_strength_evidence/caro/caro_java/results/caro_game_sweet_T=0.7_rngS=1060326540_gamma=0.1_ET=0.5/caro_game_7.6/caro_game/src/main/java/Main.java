
public class Main {

    public static void main(String[] args) {
        // No-op demonstration; this should remain void of input/output, GUI, etc.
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWin(row, col);
            checkDraw();
            if (winner == null && !draw) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private void checkWin(int row, int col) {
            char player = board[row][col];
            for (int r = Math.max(0, row - 4); r <= Math.min(size - 5, row); r++) {
                if (lineCount(r, col, 1, 0, player) > 3) {
                    winner = player;
                    return;
                }
            }
            for (int c = Math.max(0, col - 4); c <= Math.min(size - 5, col); c++) {
                if (lineCount(row, c, 0, 1, player) > 3) {
                    winner = player;
                    return;
                }
            }
            for (int r = Math.max(0, row - 4), c = Math.max(0, col - 4); r <= Math.min(size - 5, row) && c <= Math.min(size - 5, col); r++, c++) {
                if (lineCount(r, c, 1, 1, player) > 3) {
                    winner = player;
                    return;
                }
            }
            for (int r = Math min(4, row), c = Math.max(0, col - 4); r >= Math.max(0, row - 4) && c <= Math.min(size - 5, col); r--, c++) {
                if (lineCount(r, c, -1, 1, player) > 3) {
                    winner = player;
                    return;
                }
            }
        }

        private int lineCount(int row, int col, int direction_row, int direction_col, char player) {
            int count = 0;
            for (int i = 0; i < 5; i++) {
                int newRow = row + i * direction_row;
                int newCol = col + i * direction_col;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != player) {
                    break;
                }
                count++;
            }
            return count;
        }

        private void checkDraw() {
            for (char[] row : board) {
                for (char cell : row) {
                    if (cell == ' ') {
                        return;
                    }
                }
            }
            draw = true;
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