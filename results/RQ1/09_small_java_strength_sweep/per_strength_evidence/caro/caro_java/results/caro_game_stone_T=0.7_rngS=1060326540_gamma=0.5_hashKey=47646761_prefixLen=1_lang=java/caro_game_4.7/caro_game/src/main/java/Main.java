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
            if (checkWinner(row, col)) {
                winner = currentPlayer;
                return true;
            }
            if (isDraw()) {
                return true;
            }
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            return true;
        }

        private boolean checkWinner(int row, int col) {
            return checkHorizontal(row, col) || checkVertical(row, col) || checkDiagonalUp(row, col) || checkDiagonalDown(row, col);
        }

        private boolean checkHorizontal(int row, int col) {
            return checkLine(row, col, 0, 1);
        }

        private boolean checkVertical(int row, int col) {
            return checkLine(row, col, 1, 0);
        }

        private boolean checkDiagonalUp(int row, int col) {
            return checkLine(row, col, -1, 1);
        }

        private boolean checkDiagonalDown(int row, int col) {
            return checkLine(row, col, 1, 1);
        }

        private boolean checkLine(int row, int col, int deltaR, int deltaC) {
            int consecutive = 1;
            int r = row + deltaR;
            int c = col + deltaC;
            while (validCoordinates(r, c) && board[r][c] == currentPlayer) {
                consecutive++;
                r += deltaR;
                c += deltaC;
            }
            r = row - deltaR;
            c = col - deltaC;
            while (validCoordinates(r, c) && board[r][c] == currentPlayer) {
                consecutive++;
                r -= deltaR;
                c -= deltaC;
            }
            return consecutive >= 5;
        }

        private boolean validCoordinates(int row, int col) {
            return row >= 0 && col >= 0 && row < size && col < size;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return winner == null && history == size * size;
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