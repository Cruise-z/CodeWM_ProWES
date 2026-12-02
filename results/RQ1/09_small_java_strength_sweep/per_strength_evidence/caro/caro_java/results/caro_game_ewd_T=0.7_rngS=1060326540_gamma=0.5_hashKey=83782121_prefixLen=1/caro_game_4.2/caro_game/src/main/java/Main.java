import java.util.Arrays;

class Main {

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
            if (checkWin(row, col)) {
                winner = currentPlayer;
                draw = false;
            } else if (isBoardFull()) {
                draw = true;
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
                throw new IndexOutOfBoundsException("Cell coordinates out of bounds.");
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

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 1, 0) // horizontal
                    || checkDirection(row, col, 0, 1) // vertical
                    || checkDirection(row, col, 1, 1) // diagonal \
                    || checkDirection(row, col, 1, -1); // diagonal /
        }

        private boolean checkDirection(int row, int col, int dr, int dc) {
            char player = currentPlayer;
            int count = 1; // count current cell as well

            // count in the forward direction
            for (int i = 1; ; i++) {
                int newRow = row + dr * i;
                int newCol = col + dc * i;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != player) {
                    break;
                }
                count++;
                if (count == 5) {
                    return true;
                }
            }

            // count in the opposite direction
            for (int i = -1; ; i--) {
                int newRow = row + dr * i;
                int newCol = col + dc * i;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != player) {
                    break;
                }
                count++;
                if (count == 5) {
                    return true;
                }
            }

            return false;
        }

        private boolean isBoardFull() {
            return historySize == size * size;
        }
    }

    public static void main(String[] args) {
        // No-operation demonstration
    }
}