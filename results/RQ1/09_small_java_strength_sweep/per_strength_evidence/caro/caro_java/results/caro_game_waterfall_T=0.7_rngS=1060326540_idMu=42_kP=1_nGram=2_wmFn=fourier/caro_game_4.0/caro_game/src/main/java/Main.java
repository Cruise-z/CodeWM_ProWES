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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            if (winner != null || draw) {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
                draw = false;
            } else if (isBoardFull()) {
                draw = true;
                winner = null;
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
                throw new IndexOutOfBoundsException("Row and column indices must be within the board size.");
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

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 1, 0) || // Horizontal
                   checkDirection(row, col, 0, 1) || // Vertical
                   checkDirection(row, col, 1, 1) || // Diagonal \
                   checkDirection(row, col, 1, -1);  // Diagonal /
        }

        private boolean checkDirection(int row, int col, int dr, int dc) {
            int count = 1; // Start counting from the current cell
            for (int d = 1; d < 5; d++) { // We need 5 in a row
                int newRow = row + d * dr;
                int newCol = col + d * dc;
                if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            for (int d = 1; d < 5; d++) { // Check the other way in the same direction
                int newRow = row - d * dr;
                int newCol = col - d * dc;
                if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            return count >= 5;
        }

        private boolean isBoardFull() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (board[i][j] == ' ') {
                        return false;
                    }
                }
            }
            return true;
        }
    }
}