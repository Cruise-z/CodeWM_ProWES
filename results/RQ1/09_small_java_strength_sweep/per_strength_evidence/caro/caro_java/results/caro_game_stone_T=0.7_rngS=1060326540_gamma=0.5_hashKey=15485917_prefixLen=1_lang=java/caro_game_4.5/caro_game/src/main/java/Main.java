public class Main {

    public static void main(String[] args) {
        // No-op demonstration
        CaroGame game = new CaroGame(10);
        System.out.println("Game initialized successfully with size: " + game.getSize());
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
                throw new IllegalArgumentException("Board size must be at least 1.");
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || isGameOver()) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col) || checkDraw()) {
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
                throw new IndexOutOfBoundsException("Row or column index out of bounds.");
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
            if (checkDirection(row, col, 0, 1) || checkDirection(row, col, 1, 0) ||
                checkDirection(row, col, 1, 1) || checkDirection(row, col, 1, -1)) {
                winner = getCurrentPlayer();
                return true;
            }
            return false;
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            int count = 0;
            for (int i = 0; i < 4; i++) {
                int newRow = row + dRow * i;
                int newCol = col + dCol * i;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != currentPlayer) {
                    break;
                }
                count++;
            }
            for (int i = 1; i < 4; i++) {
                int newRow = row - dRow * i;
                int newCol = col - dCol * i;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != currentPlayer) {
                    break;
                }
                count++;
            }
            return count >= 4;
        }

        private boolean checkDraw() {
            return history == size * size && winner == null;
        }

        private boolean isGameOver() {
            return winner != null || isDraw();
        }
    }
}