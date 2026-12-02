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

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (winner != null || draw || row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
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

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Cell coordinates are out of bounds");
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

        private boolean checkWin(int row, int col) {
            // Check horizontal
            if (countInDirection(row, col, 0, 1) == 5) return true;
            // Check vertical
            if (countInDirection(row, col, 1, 0) == 5) return true;
            // Check diagonal (down-right)
            if (countInDirection(row, col, 1, 1) == 5) return true;
            // Check diagonal (down-left)
            if (countInDirection(row, col, 1, -1) == 5) return true;
            return false;
        }

        private int countInDirection(int row, int col, int dRow, int dCol) {
            int count = 1;
            count += countConsecutive(row, col, dRow, dCol);
            count += countConsecutive(row, col, -dRow, -dCol);
            return count;
        }

        private int countConsecutive(int row, int col, int dRow, int dCol) {
            int count = 0;
            for (int i = 1; ; i++) {
                int newRow = row + i * dRow;
                int newCol = col + i * dCol;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != currentPlayer) {
                    break;
                }
                count++;
            }
            return count;
        }

        private boolean isBoardFull() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (board[i][j] == ' ') {
                        return false;
                    }
                }
            }
            return true;
        }
    }
}