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
            if (!isValidMove(row, col)) {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
            } else if (isBoardFull()) {
                draw = true;
            } else {
                togglePlayer();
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
                throw new IndexOutOfBoundsException("Invalid row or column index");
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

        private boolean isValidMove(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size && board[row][col] == ' ' && winner == null && !draw;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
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

        private boolean checkWin(int row, int col) {
            // Check horizontal
            if (countInDirection(row, col, 0, 1) == 5) return true; // east
            if (countInDirection(row, col, 0, -1) == 5) return true; // west

            // Check vertical
            if (countInDirection(row, col, 1, 0) == 5) return true; // south
            if (countInDirection(row, col, -1, 0) == 5) return true; // north

            // Check diagonal (bottom-left to top-right)
            if (countInDirection(row, col, -1, -1) == 5) return true; // northeast
            if (countInDirection(row, col, 1, 1) == 5) return true; // southwest

            // Check diagonal (top-left to bottom-right)
            if (countInDirection(row, col, -1, 1) == 5) return true; // northwest
            if (countInDirection(row, col, 1, -1) == 5) return true; // southeast

            return false;
        }

        private int countInDirection(int row, int col, int deltaRow, int deltaCol) {
            int count = 0;
            for (int d = 0; d < 5; d++) {
                int r = row + deltaRow * d;
                int c = col + deltaCol * d;
                if (r < 0 || r >= size || c < 0 || c >= size || board[r][c] != currentPlayer) {
                    break;
                }
                count++;
            }
            return count;
        }
    }
}