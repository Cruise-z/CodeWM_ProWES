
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
            if (row < 0 || row >= size || col < 0 || col >= size || winner != null) {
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
            return checkDirections(row, col, 1, 0) ||  // Vertical
                   checkDirections(row, col, 0, 1) ||  // Horizontal
                   checkDirections(row, col, 1, 1) ||  // Diagonal /
                   checkDirections(row, col, 1, -1);   // Diagonal \
        }

        private boolean checkDirections(int row, int col, int deltaRow, int deltaCol) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + i * deltaRow;
                int c = col + i * deltaCol;
                int consecutiveCount = 0;
                for (int j = 0; j < 5; j++) {
                    int rr = r + j * deltaRow;
                    int cc = c + j * deltaCol;
                    if (rr < 0 || rr >= size || cc < 0 || cc >= size || board[rr][cc] != currentPlayer) {
                        break;
                    }
                    consecutiveCount++;
                }
                count = Math.max(count, consecutiveCount);
            }
            return count >= 5;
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
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Row or column index out of bounds.");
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