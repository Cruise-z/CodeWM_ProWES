import java.util.Arrays;

public class Main {

    public static class CaroGame {
        private static final char EMPTY = ' ';
        private static final char PLAYER_X = 'X';
        private static final char PLAYER_O = 'O';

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
                Arrays.fill(row, EMPTY);
            }
            this.currentPlayer = PLAYER_X;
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
            if (row >= 0 && row < size && col >= 0 && col < size && board[row][col] == EMPTY) {
                board[row][col] = currentPlayer;
                historySize++;
                checkForWinner(row, col);
                if (winner == null) {
                    checkForDraw();
                }
                if (winner == null) {
                    currentPlayer = (currentPlayer == PLAYER_X) ? PLAYER_O : PLAYER_X;
                }
                return true;
            }
            return false;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row >= 0 && row < size && col >= 0 && col < size) {
                return board[row][col];
            } else {
                throw new IndexOutOfBoundsException("Invalid cell coordinates.");
            }
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (char[] row : board) {
                Arrays.fill(row, EMPTY);
            }
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            historySize = 0;
        }

        private void checkForWinner(int row, int col) {
            if (checkDirection(row, col, 1, 0) // Horizontal
                    || checkDirection(row, col, 0, 1) // Vertical
                    || checkDirection(row, col, 1, 1) // Diagonal /
                    || checkDirection(row, col, 1, -1)) { // Diagonal \ {
                winner = currentPlayer;
            }
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            int count = 1; // Count the starting cell
            count += countInDirection(row, col, -deltaRow, -deltaCol);
            count += countInDirection(row, col, deltaRow, deltaCol);
            return count >= 5;
        }

        private int countInDirection(int row, int col, int deltaRow, int deltaCol) {
            char player = currentPlayer;
            int count = 0;
            for (int i = 1; ; i++) {
                int newRow = row + i * deltaRow;
                int newCol = col + i * deltaCol;
                if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == player) {
                    count++;
                } else {
                    break;
                }
            }
            return count;
        }

        private void checkForDraw() {
            if (historySize == size * size && winner == null) {
                draw = true;
            }
        }
    }

    public static void main(String[] args) {
        // No-op for demonstration purposes.
    }
}