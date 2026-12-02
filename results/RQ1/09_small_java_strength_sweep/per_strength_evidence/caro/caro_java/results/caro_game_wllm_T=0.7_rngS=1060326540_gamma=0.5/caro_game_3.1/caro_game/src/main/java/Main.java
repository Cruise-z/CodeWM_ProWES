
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

        // A02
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
            this.historySize = 0;
        }

        // A03
        public int getSize() {
            return this.size;
        }

        // A04
        public char getCurrentPlayer() {
            return this.currentPlayer;
        }

        // A05
        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            if (winner != null || isBoardFull()) {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (checkWin(row, col)) {
                winner = Character.valueOf(currentPlayer);
                draw = false;
            } else if (isBoardFull()) {
                draw = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        // A06
        public Character getWinner() {
            return this.winner;
        }

        // A07
        public boolean isDraw() {
            return this.draw;
        }

        // A08
        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Invalid cell indices");
            }
            return this.board[row][col];
        }

        // A09
        public int getHistorySize() {
            return this.historySize;
        }

        // A10
        public void reset() {
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.historySize = 0;
        }

        private boolean isBoardFull() {
            for (char[] row : board) {
                for (char cell : row) {
                    if (cell == ' ') {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean checkWin(int row, int col) {
            return checkLine(row, col, 0, 1) ||  // Horizontal
                   checkLine(row, col, 1, 0) ||  // Vertical
                   checkLine(row, col, 1, 1) ||  // Diagonal down-right
                   checkLine(row, col, 1, -1);   // Diagonal down-left
        }

        private boolean checkLine(int row, int col, int deltaRow, int deltaCol) {
            char player = board[row][col];
            int count = 0;
            for (int i = -4; i <= 4; i++) {
                int newRow = row + i * deltaRow;
                int newCol = col + i * deltaCol;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size) {
                    continue;
                }
                if (board[newRow][newCol] == player) {
                    count++;
                    if (count >= 5) {
                        return true;
                    }
                } else {
                    count = 0;
                }
            }
            return false;
        }
    }
}