public class Main {

    public static void main(String[] args) {
        // No-op demonstration or setup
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

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (winner != null || draw) {
                return false;
            }
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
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

        private boolean checkWin(int row, int col) {
            // Check horizontal
            if (countInDirection(row, col, 0, -1) + countInDirection(row, col, 0, 1) + 1 >= 5) return true;
            // Check vertical
            if (countInDirection(row, col, -1, 0) + countInDirection(row, col, 1, 0) + 1 >= 5) return true;
            // Check diagonal '/'
            if (countInDirection(row, col, -1, -1) + countInDirection(row, col, 1, 1) + 1 >= 5) return true;
            // Check diagonal '\'
            if (countInDirection(row, col, -1, 1) + countInDirection(row, col, 1, -1) + 1 >= 5) return true;
            return false;
        }

        private int countInDirection(int row, int col, int deltaRow, int deltaCol) {
            int count = 0;
            for (int i = 1; i < 5; i++) {
                int newRow = row + deltaRow * i;
                int newCol = col + deltaCol * i;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != currentPlayer) {
                    break;
                }
                count++;
            }
            return count;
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
            return historySize;
        }

        public void reset() {
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.historySize = 0;
        }
    }
}