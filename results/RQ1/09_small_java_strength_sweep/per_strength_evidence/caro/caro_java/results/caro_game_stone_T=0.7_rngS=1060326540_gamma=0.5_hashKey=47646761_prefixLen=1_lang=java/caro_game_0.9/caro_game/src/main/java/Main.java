public class Main {

    public static void main(String[] args) {
        // No-op demonstration; leaves no persistent global state.
    }

    public static class CaroGame {
        private final int size;
        private final char[][] board;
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col)) {
                winner = Character.valueOf(currentPlayer);
                return true;
            }
            if (isBoardFull()) {
                draw = true;
                return true;
            }
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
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

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 1, 0) ||  // Horizontal
                   checkDirection(row, col, 0, 1) ||  // Vertical
                   checkDirection(row, col, 1, 1) ||  // Diagonal /
                   checkDirection(row, col, 1, -1);   // Diagonal \
        }

        private boolean checkDirection(int row, int col, int dr, int dc) {
            int count = 1;
            count += countInDirection(row, col, dr, dc);
            count += countInDirection(row, col, -dr, -dc);
            return count >= 5;
        }

        private int countInDirection(int row, int col, int dr, int dc) {
            int r = row + dr;
            int c = col + dc;
            int count = 0;
            while (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                count++;
                r += dr;
                c += dc;
            }
            return count;
        }

        private boolean isBoardFull() {
            return history == size * size;
        }
    }
}