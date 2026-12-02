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
            if (winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWin(row, col);
            checkDraw();
            if (winner == null) {
                togglePlayer();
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
                throw new IndexOutOfBoundsException("Cell index out of bounds");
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

        private void initializeBoard() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
            }
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        private void checkWin(int row, int col) {
            if (checkLine(row, col, 0, 1) || // Horizontal
                checkLine(row, col, 1, 0) || // Vertical
                checkLine(row, col, 1, 1) || // Diagonal \
                checkLine(row, col, -1, 1))  // Diagonal /
            {
                winner = Character.valueOf(currentPlayer);
            }
        }

        private boolean checkLine(int row, int col, int dRow, int dCol) {
            int count = 0;
            char symbol = board[row][col];
            int r, c;
            r = row + 2 * dRow;
            c = col + 2 * dCol;
            if (inBounds(r, c) && board[r][c] == symbol) {
                count += checkDirection(row, col, -dRow, -dCol, symbol);
            }
            r = row + dRow;
            c = col + dCol;
            if (inBounds(r, c) && board[r][c] == symbol) {
                count += checkDirection(row, col, dRow, dCol, symbol);
            }
            return count >= 3;
        }

        private int checkDirection(int row, int col, int dRow, int dCol, char symbol) {
            int count = 0;
            int r, c;
            r = row + dRow;
            c = col + dCol;
            while (inBounds(r, c) && board[r][c] == symbol) {
                count++;
                r += dRow;
                c += dCol;
            }
            return count;
        }

        private boolean inBounds(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size;
        }

        private void checkDraw() {
            if (history >= size * size && winner == null) {
                draw = true;
            }
        }
    }
}