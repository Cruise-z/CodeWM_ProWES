public class Main {

    public static void main(String[] args) {
        // No-op demonstration; may run a no-op demonstration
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
                throw new IllegalArgumentException("Board size must be at least 1");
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
            checkWin(row, col);
            if (winner == null && history == size * size) {
                draw = true;
            }
            if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private void checkWin(int row, int col) {
            char symbol = board[row][col];
            if (checkDirection(row, col, 1, 0, symbol) ||  // Horizontal
                checkDirection(row, col, 0, 1, symbol) ||  // Vertical
                checkDirection(row, col, 1, 1, symbol) ||  // Diagonal \
                checkDirection(row, col, 1, -1, symbol)) { // Diagonal /
                winner = symbol;
            }
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol, char symbol) {
            int count = 1;
            for (int i = 1; i < 5; i++) {
                int newRow = row + dRow * i;
                int newCol = col + dCol * i;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != symbol) {
                    break;
                }
                count++;
            }
            for (int i = 1; i < 5; i++) {
                int newRow = row - dRow * i;
                int newCol = col - dCol * i;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != symbol) {
                    break;
                }
                count++;
            }
            return count >= 5;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Cell indices out of bounds");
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