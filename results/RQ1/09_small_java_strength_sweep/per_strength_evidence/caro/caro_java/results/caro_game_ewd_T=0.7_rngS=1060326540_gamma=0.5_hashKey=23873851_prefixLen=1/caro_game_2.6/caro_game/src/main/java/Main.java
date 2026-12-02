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

            board[row][col] = currentPlayer;
            history++;

            if (checkWin(row, col)) {
                winner = currentPlayer;
            } else if (checkDraw()) {
                draw = true;
            } else {
                togglePlayer();
            }

            return true;
        }

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 0, 1) || // Horizontal
                   checkDirection(row, col, 1, 0) || // Vertical
                   checkDirection(row, col, 1, 1) || // Diagonal \
                   checkDirection(row, col, -1, 1);  // Diagonal /
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            int count = 0;
            char symbol = board[row][col];

            for (int i = -4; i <= 0; i++) {
                int r = row + i * dRow;
                int c = col + i * dCol;
                int连胜 = 0;

                for (int j = 0; j < 5; j++) {
                    int rr = r + j * dRow;
                    int cc = c + j * dCol;
                    if (rr >= 0 && rr < size && cc >= 0 && cc < size && board[rr][cc] == symbol) {
                        连胜++;
                    } else {
                        连胜 = 0;
                    }

                    if (连胜 == 5) {
                        return true;
                    }
                }
            }

            return false;
        }

        private boolean checkDraw() {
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
                throw new IndexOutOfBoundsException("Cell coordinates are out of bounds");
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