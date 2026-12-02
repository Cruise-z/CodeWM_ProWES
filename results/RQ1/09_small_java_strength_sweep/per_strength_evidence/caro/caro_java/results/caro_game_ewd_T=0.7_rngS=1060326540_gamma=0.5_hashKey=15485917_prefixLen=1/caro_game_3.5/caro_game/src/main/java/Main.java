public class Main {

    public static class CaroGame {
        private int size;
        private char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int history;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0");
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
            if (!isValidMove(row, col)) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col) || checkDraw()) {
                winner = checkWin(row, col) ? currentPlayer : null;
                draw = checkDraw();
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
                throw new IndexOutOfBoundsException("Row or column index out of bounds");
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

        private boolean isValidMove(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size && board[row][col] == ' ' && winner == null;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        private boolean checkWin(int row, int col) {
            // Check horizontal
            if (checkDirection(row, col, 0, 1)) return true; // Right
            if (checkDirection(row, col, 0, -1)) return true; // Left
            // Check vertical
            if (checkDirection(row, col, 1, 0)) return true; // Down
            if (checkDirection(row, col, -1, 0)) return true; // Up
            // Check diagonal /
            if (checkDirection(row, col, -1, 1)) return true; // Up-right
            if (checkDirection(row, col, 1, -1)) return true; // Down-left
            // Check diagonal \
            if (checkDirection(row, col, 1, 1)) return true; // Down-right
            if (checkDirection(row, col, -1, -1)) return true; // Up-left
            return false;
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            char player = board[row][col];
            int count = 0;
            for (int i = 0; i < 5; i++) {
                int newRow = row + dRow * i;
                int newCol = col + dCol * i;
                if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == player) {
                    count++;
                } else {
                    break;
                }
                if (count == 5) {
                    return true;
                }
            }
            return false;
        }

        private boolean checkDraw() {
            if (winner != null) {
                return false;
            }
            for (char[] row : board) {
                for (char cell : row) {
                    if (cell == ' ') {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public static void main(String[] args) {
        // No-op demonstration
        CaroGame game = new CaroGame(10);
        game.play(0, 0);
        game.play(1, 0);
        game.play(0, 1);
        game.play(1, 1);
        game.play(0, 2);
        game.play(1, 2);
        game.play(0, 3);
        game.play(1, 3);
        game.play(0, 4);
    }
}