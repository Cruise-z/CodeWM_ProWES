public class Main {

    static void main(String[] args) {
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
            initBoard();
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

            if (checkWin(row, col)) {
                winner = currentPlayer;
            } else if (isBoardFull()) {
                draw = true;
            } else {
                toggleCurrentPlayer();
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
                throw new IndexOutOfBoundsException("Cell coordinates are out of bounds");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
        }

        public void reset() {
            initBoard();
            currentPlayer = 'X';
            winner = null;
            draw = false;
            history = 0;
        }

        private void initBoard() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
            }
        }

        private void toggleCurrentPlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        private boolean isBoardFull() {
            return history == size * size;
        }

        private boolean checkWin(int row, int col) {
            return checkLine(row, col, -1, 0) ||    // Vertical
                   checkLine(row, col, 0, -1) ||    // Horizontal
                   checkLine(row, col, -1, -1) ||   // Diagonal \
                   checkLine(row, col, -1, 1);      // Diagonal /
        }

        private boolean checkLine(int row, int col, int dRow, int dCol) {
            int count = 0;
            char symbol = board[row][col];

            int r, c;
            r = row + 2 * dRow;
            c = col + 2 * dCol;
            if (inBoundsAndMatches(symbol, r, c, dRow, dCol)) count += 2;
            if (inBoundsAndMatches(symbol, r, c, dRow, dCol)) count += 2;
            if (inBoundsAndMatches(symbol, r, c, dRow, dCol)) count += 2;

            r = row + 2 * -dRow;
            c = col + 2 * -dCol;
            if (inBoundsAndMatches(symbol, r, c, -dRow, -dCol)) count += 2;
            if (inBoundsAndMatches(symbol, r, c, -dRow, -dCol)) count += 2;
            if (inBoundsAndMatches(symbol, r, c, -dRow, -dCol)) count += 2;

            r = row + 3 * -dRow;
            c = col + 3 * -dCol;
            if (inBoundsAndMatches(symbol, r, c, -dRow, -dCol)) count += 2;
            if (inBoundsAndMatches(symbol, r, c, -dRow, -dCol)) count += 2;

            r = row + 3 * dRow;
            c = col + 3 * dCol;
            if (inBoundsAndMatches(symbol, r, c, dRow, dCol)) count += 2;
            if (inBoundsAndMatches(symbol, r, c, dRow, dCol)) count += 2;

            r = row + 2 * -dRow;
            c = col + 2 * -dCol;
            if (inBoundsAndMatches(symbol, r, c, -dRow, -dCol)) count += 2;
            r = row + 2 * dRow;
            c = col + 2 * dCol;
            if (inBoundsAndMatches(symbol, r, c, dRow, dCol)) count += 2;

            r = row + 2 * -dRow;
            c = col + 2 * -dCol;
            if (inBoundsAndMatches(symbol, r, c, -dRow, -dCol)) count += 2;
            r = row + 2 * 0;
            c = col + 2 * 0;
            if (inBoundsAndMatches(symbol, r, c, -dRow, -dCol)) count += 2;

            return count >= 3;
        }

        private boolean inBoundsAndMatches(char symbol, int r, int c, int dRow, int dCol) {
            if (r < 0 || r >= size || c < 0 || c >= size) {
                return false;
            }
            return symbol == board[r][c];
        }
    }
}