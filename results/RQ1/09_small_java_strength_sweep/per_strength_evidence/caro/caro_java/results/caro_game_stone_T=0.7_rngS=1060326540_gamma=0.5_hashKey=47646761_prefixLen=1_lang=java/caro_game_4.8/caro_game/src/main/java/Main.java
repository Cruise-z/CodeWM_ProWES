public class Main {

    public static void main(String[] args) {
        // This method is intended to demonstrate the CaroGame, if needed.
        // Currently, it just starts and exits without performing any I/O or side-effects.
        // Future enhancements could involve running a small demonstration of the CaroGame.
        // For now, it's a no-op.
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
                throw new IllegalArgumentException("Board size must be greater than 0.");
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
            if (row < 0 || col < 0 || row >= size || col >= size || board[row][col] != ' ' || winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWinner(row, col) || checkDraw()) {
                return true;
            }
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            return true;
        }

        private boolean checkWinner(int row, int col) {
            if (findSequenceCount(row, 0, 0, 1) >= 5 ||
                findSequenceCount(0, col, 1, 0) >= 5 ||
                findSequenceCount(0, 0, 1, 1) >= 5 ||
                findSequenceCount(size - 1, 0, -1, 1) >= 5) {
                winner = currentPlayer;
                return true;
            }
            return false;
        }

        private int findSequenceCount(int row, int col, int deltaRow, int deltaCol) {
            int sequenceLength = 0;
            for (int i = -4; i <= 4; i++) {
                int r = row + i * deltaRow;
                int c = col + i * deltaCol;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                    sequenceLength++;
                    if (sequenceLength == 5) {
                        return sequenceLength;
                    }
                } else {
                    sequenceLength = 0;
                }
            }
            return 0;
        }

        private boolean checkDraw() {
            if (history == size * size) {
                draw = true;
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
            if (row < 0 || col < 0 || row >= size || col >= size) {
                throw new IndexOutOfBoundsException("Invalid cell coordinates.");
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