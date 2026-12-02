
public class Main {

    public static void main(String[] args) {
        // No-op demonstration or entry point; leaves no persistent global state.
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
            this.historySize = 0;
        }

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || col < 0 || row >= size || col >= size || winner != null) {
                return false;
            }
            if (board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (isWinningMove(row, col)) {
                winner = currentPlayer;
                return true;
            }
            if (isDraw()) {
                return true;
            }
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            return true;
        }

        private boolean isWinningMove(int row, int col) {
            int directions[][] = {{0, 1}, {1, 0}, {1, 1}, {-1, 1}}; // Horizontal, Vertical, Diagonal (down-right), Diagonal (up-right)
            for (int[] direction : directions) {
                int count = 1; // Start counting with the current move
                for (int i = 1; i < 5; i++) { // Try the next 4 cells in the current direction
                    int r = row + direction[0] * i;
                    int c = col + direction[1] * i;
                    if (r < 0 || c < 0 || r >= size || c >= size || board[r][c] != currentPlayer) {
                        break;
                    }
                    count++;
                    if (count == 5) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean isDraw() {
            if (historySize < size * size) {
                return false;
            }
            for (char[] row : board) {
                for (char cell : row) {
                    if (cell == ' ') {
                        return false;
                    }
                }
            }
            draw = true;
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || col < 0 || row >= size || col >= size) {
                throw new IndexOutOfBoundsException("Invalid row or column index.");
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
    }
}