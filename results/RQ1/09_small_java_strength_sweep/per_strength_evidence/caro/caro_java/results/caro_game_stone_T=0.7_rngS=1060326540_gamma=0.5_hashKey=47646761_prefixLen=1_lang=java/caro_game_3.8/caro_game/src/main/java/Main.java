public class Main {

    public static void main(String[] args) {
        // This method is intended to demonstrate the CaroGame, if needed.
        // Currently, it just returns without performing any action.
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
            this.historySize = 0;
        }

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size || winner != null || draw) {
                return false;
            }
            if (board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (isWinningMove(row, col) || isDraw()) {
                return true;
            }
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            if (historySize < size * size) {
                return false;
            }
            if (winner != null) {
                return false;
            }
            draw = true;
            return true;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Invalid row or column index");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            historySize = 0;
        }

        private boolean isWinningMove(int row, int col) {
            if (isWinningDirection(row, col, 1, 0) || isWinningDirection(row, col, 0, 1)
                || isWinningDirection(row, col, 1, 1) || isWinningDirection(row, col, 1, -1)) {
                winner = currentPlayer;
                return true;
            }
            return false;
        }

        private boolean isWinningDirection(int row, int col, int deltaRow, int deltaCol) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + i * deltaRow;
                int c = col + i * deltaCol;
                if (isWithinBounds(r, c) && board[r][c] == currentPlayer) {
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

        private boolean isWithinBounds(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size;
        }
    }
}