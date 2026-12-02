public class Main {

    public static void main(String[] args) {
        // No-op demonstration; can be used for debugging purposes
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
                throw new IllegalArgumentException("Board size must be greater than 0.");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                for (int i = 0; i < size; i++) {
                    row[i] = ' ';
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
            if (row < 0 || row >= size || col < 0 || col >= size || winner != null || draw) {
                return false;
            }
            if (board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
            } else if (history == size * size) {
                draw = true;
            } else {
                togglePlayer();
            }
            return true;
        }

        private boolean checkWin(int row, int col) {
            return checkLine(row, col, 0, 1) || // Horizontal
                   checkLine(row, col, 1, 0) || // Vertical
                   checkLine(row, col, 1, 1) || // Diagonal /
                   checkLine(row, col, 1, -1);  // Diagonal \
        }

        private boolean checkLine(int row, int col, int rowOffset, int colOffset) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + i * rowOffset;
                int c = col + i * colOffset;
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
                throw new IndexOutOfBoundsException("Cell indices out of bounds.");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
        }

        public void reset() {
            for (char[] row : board) {
                for (int i = 0; i < size; i++) {
                    row[i] = ' ';
                }
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            history = 0;
        }
    }
}