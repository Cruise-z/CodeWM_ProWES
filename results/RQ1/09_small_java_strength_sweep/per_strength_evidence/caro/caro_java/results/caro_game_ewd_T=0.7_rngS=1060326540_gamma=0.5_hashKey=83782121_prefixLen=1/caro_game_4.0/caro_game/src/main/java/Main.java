import java.util.Arrays;

class Main {

    public static void main(String[] args) {
        // No-op demonstration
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
                throw new IllegalArgumentException("Size must be greater than 0.");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                Arrays.fill(row, ' ');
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            checkForWinner(row, col);
            if (winner == null && isDraw()) {
                this.draw = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return historySize == size * size && winner == null;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException();
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (char[] row : board) {
                Arrays.fill(row, ' ');
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            historySize = 0;
        }

        private void checkForWinner(int row, int col) {
            if (checkWinningCondition(board, row, col, 0, 1)  // Horizontal
                    || checkWinningCondition(board, row, col, 1, 0) // Vertical
                    || checkWinningCondition(board, row, col, 1, 1) // Diagonal /
                    || checkWinningCondition(board, row, col, 1, -1)) { // Diagonal \
                winner = currentPlayer;
            }
        }

        private boolean checkWinningCondition(char[][] board, int startX, int startY, int deltaX, int deltaY) {
            char player = board[startX][startY];
            for (int i = -4; i <= 0; i++) {
                boolean inBoundsAndEqual = true;
                for (int j = 0; j < 5; j++) {
                    int currX = startX + i + j * deltaX;
                    int currY = startY + i + j * deltaY;
                    if (currX < 0 || currX >= size || currY < 0 || currY >= size || board[currX][currY] != player) {
                        inBoundsAndEqual = false;
                        break;
                    }
                }
                if (inBoundsAndEqual) {
                    return true;
                }
            }
            return false;
        }
    }
}