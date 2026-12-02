public class Main {

    public static void main(String[] args) {
        // This method is intended to demonstrate the CaroGame, if needed.
        // Currently, it just starts and exits without performing any I/O or side-effects.
        // Future enhancements could include a console UI or automated game simulations.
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
            if (row < 0 || col < 0 || row >= size || col >= size || winner != null || draw) {
                return false;
            }
            if (board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            checkWin(row, col);
            if (winner == null && isDraw()) {
                this.draw = true;
            } else if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private void checkWin(int row, int col) {
            if (checkDirection(row, col, 0, 1) || checkDirection(row, col, 1, 0) ||
                checkDirection(row, col, 1, 1) || checkDirection(row, col, 1, -1)) {
                this.winner = currentPlayer;
            }
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            int consecutiveCount = 1;
            for (int i = 1; i < 5; i++) {
                int r = row + deltaRow * i;
                int c = col + deltaCol * i;
                if (r < 0 || c < 0 || r >= size || c >= size || board[r][c] != currentPlayer) {
                    break;
                }
                consecutiveCount++;
            }
            for (int i = 1; i < 5; i++) {
                int r = row - deltaRow * i;
                int c = col - deltaCol * i;
                if (r < 0 || c < 0 || r >= size || c >= size || board[r][c] != currentPlayer) {
                    break;
                }
                consecutiveCount++;
            }
            return consecutiveCount >= 5;
        }

        public boolean isDraw() {
            return historySize == size * size;
        }

        public Character getWinner() {
            return winner;
        }

        public char getCell(int row, int col) {
            if (row < 0 || col < 0 || row >= size || col >= size) {
                throw new IndexOutOfBoundsException("Invalid cell coordinates.");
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
}