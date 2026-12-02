
public class Main {

    public static void main(String[] args) {
        // No-op demonstration; Main will exit here and cleanup no states.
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
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || (winner != null)) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
            } else if (history == size * size) {
                draw = true;
            } else {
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
                throw new IndexOutOfBoundsException("Board dimensions exceeded");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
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
            history = 0;
        }

        private boolean checkWin(int row, int col) {
            char player = board[row][col];
            for (int r = Math.max(0, row - 4); r <= Math.min(size - 5, row); r++) {
                if (cellEqualAtRowColumn(row, col, r, col, player)) {
                    return true;
                }
            }
            for (int c = Math.max(0, col - 4); c <= Math.min(size - 5, col); c++) {
                if (cellEqualAtRowColumn(row, col, row, c, player)) {
                    return true;
                }
            }
            for (int r = Math.max(0, row - 4), c = Math.max(0, col - 4); r <= Math.min(size - 5, row) && c <= Math.min(size - 5, col); r++, c++) {
                if (cellEqualAtRowColumn(row, col, r, c, player)) {
                    return true;
                }
            }
            for (int r = Math min size - 4, row, c = Math.max(0, col - 4); r >= Math.max(0, row - 4) && c <= Math.min(size - 5, col); r--, c++) {
                if (cellEqualAtRowColumn(row, col, r, c, player)) {
                    return true;
                }
            }
            return false;
        }

        private boolean cellEqualAtRowColumn(int row, int col, int newRow, int newCol, char player) {
            for (int r = newRow; r < newRow + 5; r++) {
                for (int c = newCol; c < newCol + 5; c++) {
                    if (r != row || c != col) {
                        if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == player) {
                            continue;
                        } else {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
    }
}