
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
        private int history;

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
            this.history = 0;
        }

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || winner != null) {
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
            return checkDirection(row, col, 1, 0) ||  // Horizontal
                   checkDirection(row, col, 0, 1) ||  // Vertical
                   checkDirection(row, col, 1, 1) ||  // Diagonal /
                   checkDirection(row, col, 1, -1);   // Diagonal \
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            int count = 1; // Start counting from the current cell
            for (int i = 1; i < 5; i++) { // Check up to 4 cells in the direction
                int newRow = row + i * deltaRow;
                int newCol = col + i * deltaCol;
                if (isValidCell(newRow, newCol) && board[newRow][newCol] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            for (int i = 1; i < 5; i++) { // Check up to 4 cells in the opposite direction
                int newRow = row - i * deltaRow;
                int newCol = col - i * deltaCol;
                if (isValidCell(newRow, newCol) && board[newRow][newCol] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            return count >= 5;
        }

        private boolean isValidCell(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        private boolean isBoardFull() {
            return history == size * size;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Row or column index is out of bounds");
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
    }
}