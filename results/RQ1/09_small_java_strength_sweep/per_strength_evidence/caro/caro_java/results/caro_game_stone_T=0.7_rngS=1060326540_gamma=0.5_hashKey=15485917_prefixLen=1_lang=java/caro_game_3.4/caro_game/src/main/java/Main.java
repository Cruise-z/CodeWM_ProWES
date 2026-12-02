public class Main {

    public static void main(String[] args) {
        // No-op demonstration, returns without IO or GUI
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || isGameOver()) {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
                return true;
            }
            if (isBoardFull()) {
                draw = true;
                return true;
            }
            togglePlayer();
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
                throw new IndexOutOfBoundsException("Row or column index out of bounds");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            board = new char[size][size];
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            historySize = 0;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 0, 1) ||  // Horizontal
                   checkDirection(row, col, 1, 0) ||  // Vertical
                   checkDirection(row, col, 1, 1) ||  // Diagonal down-right
                   checkDirection(row, col, 1, -1);   // Diagonal down-left
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + dRow * i;
                int c = col + dCol * i;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                    count++;
                    if (count == 5) {
                        return true;
                    }
                } else {
                    count = 0;
                }
            }
            return false;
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

        private boolean isGameOver() {
            return winner != null || draw;
        }
    }
}