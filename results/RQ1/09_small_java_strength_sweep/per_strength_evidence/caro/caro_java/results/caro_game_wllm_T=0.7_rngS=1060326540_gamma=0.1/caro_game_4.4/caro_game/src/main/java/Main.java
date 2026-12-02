
public class Main {

    public static void main(String[] args) {
        // No IO or GUI; may run a no-op demonstration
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || (winner != null)) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWin(row, col);
            if (winner == null && isBoardFull()) {
                draw = true;
            }
            if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private void checkWin(int row, int col) {
            char player = board[row][col];
            if (checkDirection(row, col, 1, 0, player) || checkDirection(row, col, 0, 1, player) ||
                checkDirection(row, col, 1, 1, player) || checkDirection(row, col, 1, -1, player)) {
                winner = player;
            }
        }

        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, char player) {
            for (int i = 0; i < 4; i++) {
                if (row + deltaRow * i < 0 || row + deltaRow * i >= size || col + deltaCol * i < 0 || col + deltaCol * i >= size ||
                    board[row + deltaRow * i][col + deltaCol * i] != player) {
                    break;
                }
                if (i == 4) {
                    return true;
                }
            }
            for (int i = 1; i < 4; i++) {
                if (row - deltaRow * i < 0 || row - deltaRow * i >= size || col - deltaCol * i < 0 || col - deltaCol * i >= size ||
                    board[row - deltaRow * i][col - deltaCol * i] != player) {
                    break;
                }
                if (i == 4) {
                    return true;
                }
            }
            for (int i = -1, j = 1; i < 4; i++, j--) {
                if (row + deltaRow * i < 0 || row + deltaRow * i >= size || col + deltaCol * i < 0 || col + deltaCol * i >= size ||
                    board[row + deltaRow * i][col + deltaCol * i] != player) {
                    break;
                }
                if (j == 4) {
                    return true;
                }
            }
            for (int i = 1, j = -1; i < 4; i++, j--) {
                if (row - deltaRow * i < 0 || row - deltaRow * i >= size || col - deltaCol * i < 0 || col - deltaCol * i >= size ||
                    board[row - deltaRow * i][col - deltaCol * i] != player) {
                    break;
                }
                if (j == 4) {
                    return true;
                }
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

        private boolean isBoardFull() {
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
}