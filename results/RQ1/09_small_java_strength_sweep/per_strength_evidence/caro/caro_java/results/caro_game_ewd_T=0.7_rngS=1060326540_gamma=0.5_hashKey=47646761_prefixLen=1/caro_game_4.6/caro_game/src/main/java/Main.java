
public class Main {

    static class CaroGame {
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
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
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
            if (checkWin(row, col) || checkDraw()) {
                return true;
            }
            currentPlayer = currentPlayer == 'X' ? 'O' : 'X';
            return true;
        }

        private boolean checkWin(int row, int col) {
            if ((winner = checkDirections(row, col, 1, 0)) != null) return true;  // Horizontal check
            if ((winner = checkDirections(row, col, 0, 1)) != null) return true;  // Vertical check
            if ((winner = checkDirections(row, col, 1, 1)) != null) return true;  // Diagonal down-right
            if ((winner = checkDirections(row, col, 1, -1)) != null) return true;  // Diagonal down-left
            return false;
        }

        private Character checkDirections(int row, int col, int deltaRow, int deltaCol) {
            int count = 1;  // Start counting with the current move

            // Check one side along direction
            int r = row, c = col;
            for (; ; r += deltaRow, c += deltaCol) {
                if (r < 0 || c < 0 || r >= size || c >= size || board[r][c] != board[row][col]) {
                    break;
                }
                count++;
            }
            // Check opposite side along direction
            r = row; c = col;
            for (; ; r -= deltaRow, c -= deltaCol) {
                if (r < 0 || c < 0 || r >= size || c >= size || board[r][c] != board[row][col]) {
                    break;
                }
                count++;
            }
            if (count >= 5) {
                return board[row][col];  // Winner found
            }
            return null;  // Winner not found
        }

        private boolean checkDraw() {
            if (historySize < size * size) return false;
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (board[i][j] == ' ') return false;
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
                throw new IndexOutOfBoundsException("Invalid cell index.");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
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
            historySize = 0;
        }
    }

    public static void main(String[] args) {
        // Entry-point method; no-op demonstration for now
    }
}