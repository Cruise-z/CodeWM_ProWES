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

        private void initializeBoard() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
            }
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
                draw = false;
            } else if (isBoardFull()) {
                draw = true;
            } else {
                togglePlayer();
            }

            return true;
        }

        private boolean checkWin(int row, int col) {
            return checkLine(row, col, 0, 1) || // Horizontal
                   checkLine(row, col, 1, 0) || // Vertical
                   checkLine(row, col, 1, 1) || // Diagonal \
                   checkLine(row, col, 1, -1);  // Diagonal /
        }

        private boolean checkLine(int row, int col, int dRow, int dCol) {
            int count = 0;
            int r, c;
            char player = board[row][col];

            for (int i = -4; i <= 0; i++) {
                r = row + i * dRow;
                c = col + i * dCol;
                if (isValidPosition(r, c) && board[r][c] == player) {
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

        private boolean isValidPosition(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size;
        }

        private boolean isBoardFull() {
            return history == size * size;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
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
    }
}