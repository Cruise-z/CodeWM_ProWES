public class Main {

    public static void main(String[] args) {
        // No-op demonstration; may run a no-op demonstration; leaves no persistent global state.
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || isGameOver()) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWin(row, col);
            if (!isGameOver()) {
                togglePlayer();
            }
            return true;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        private void checkWin(int row, int col) {
            if (checkDirection(row, col, 0, 1) || checkDirection(row, col, 1, 0) ||
                checkDirection(row, col, 1, 1) || checkDirection(row, col, 1, -1)) {
                winner = currentPlayer;
                draw = false;
            } else if (history == size * size) {
                draw = true;
                winner = null;
            }
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + dRow * i;
                int c = col + dCol * i;
                int consecutive = 0;
                for (int j = 0; j < 5; j++) {
                    int newRow = r + dRow * j;
                    int newCol = c + dCol * j;
                    if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size &&
                        board[newRow][newCol] == currentPlayer) {
                        consecutive++;
                        if (consecutive == 5) {
                            return true;
                        }
                    } else {
                        consecutive = 0;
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
                throw new IndexOutOfBoundsException("Row or column index out of bounds.");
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

        private boolean isGameOver() {
            return winner != null || draw;
        }
    }
}