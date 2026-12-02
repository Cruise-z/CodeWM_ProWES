public class Main {

    public static void main(String[] args) {
        // No-op demonstration; may run a simple setup and teardown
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
        
        // Verify win condition
        assert Character.valueOf('X').equals(game.getWinner());
        assert !game.isDraw();
        assert game.getHistorySize() == 9;
        assert game.getCell(0, 0) == 'X';
        assert game.getCell(0, 1) == 'X';
        assert game.getCell(0, 2) == 'X';
        assert game.getCell(0, 3) == 'X';
        assert game.getCell(0, 4) == 'X';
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
            if (isTerminal()) {
                return false;
            }
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
                draw = false;
                return true;
            } else if (isDraw()) {
                draw = true;
                return true;
            } else {
                togglePlayer();
            }
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return history == size * size && winner == null;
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
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            history = 0;
        }

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 1, 0) ||  // Horizontal
                   checkDirection(row, col, 0, 1) ||  // Vertical
                   checkDirection(row, col, 1, 1) ||  // Diagonal \
                   checkDirection(row, col, 1, -1);   // Diagonal /
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + dRow * i;
                int c = col + dCol * i;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                    count++;
                    if (count == 5) {
                        return true;
                    }
                } else {
                    count = 0;
                }
            }
            return false;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        private boolean isTerminal() {
            return winner != null || isDraw();
        }
    }
}