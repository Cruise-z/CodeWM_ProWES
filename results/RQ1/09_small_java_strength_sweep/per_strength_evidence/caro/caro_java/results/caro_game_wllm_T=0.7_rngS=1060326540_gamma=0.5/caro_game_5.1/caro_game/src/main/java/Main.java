
public class Main {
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
                throw new IllegalArgumentException("Board size must be at least 1");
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
            if (winner != null || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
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
            return this.draw && this.winner == null;
        }

        // A08
        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Invalid cell access");
            }
            return this.board[row][col];
        }

        // A09
        public int getHistorySize() {
            return this.historySize;
        }

        // A10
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
            return checkLine(row, col, 0, 1) ||  // Horizontal win
                   checkLine(row, col, 1, 0) ||  // Vertical win
                   checkLine(row, col, 1, 1) ||  // Diagonal down right win
                   checkLine(row, col, 1, -1);   // Diagonal down left win
        }

        private boolean checkLine(int row, int col, int deltaRow, int deltaCol) {
            char player = board[row][col];
            int count = 0;
            for (int offset = -(size > 4 ? 4 : size - 1); offset <= 4; offset++) {
                int newRow = row + offset * deltaRow;
                int newCol = col + offset * deltaCol;
                if (isValidPosition(newRow, newCol)) {
                    if (board[newRow][newCol] == player) {
                        count++;
                        if (count >= 5) {
                            return true;
                        }
                    } else {
                        count = 0; // Reset consecutive count if mismatch occurs
                    }
                } else if (offset < 0) continue; // Only check forward from valid cells
                else break; // No point in checking if we've moved past bounds once
            }
            return false;
        }

        private boolean isBoardFull() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (board[i][j] == ' ') return false;
                }
            }
            return true;
        }

        private boolean isValidPosition(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size;
        }
    }

    // A01
    public static void main(String[] args) {}
}