
public class Main {

    public static void main(String[] args) {
        // Thin entry point that returns without side effects.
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
                throw new IllegalArgumentException("Board size must be at least 1.");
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
            this.history = 0;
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkForWin(row, col);
            if (winner == null &&(history == size * size)) {
                draw = true;
            }
            if (winner == null) {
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
                throw new IndexOutOfBoundsException("Invalid row or column index: row=" + row + ", col=" + col);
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

        private void checkForWin(int row, int col) {
            char[][] directions = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};
            for (char[] d : directions) {
                if (fiveInALine(row, col, d[0], d[1])) {
                    winner = currentPlayer;
                    return;
                }
            }
        }

        private boolean fiveInALine(int row, int col, int dr, int dc) {
            char player = board[row][col];
            for (int count = 1; count < 5; count++) {
                int newRow = row + dr * count;
                int newCol = col + dc * count;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != player) {
                    break;
                }
                if (count == 4) {
                    return true;
                }
            }
            for (int count = 1; count < 5; count++) {
                int newRow = row - dr * count;
                int newCol = col - dc * count;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != player) {
                    break;
                }
                if (count == 4) {
                    return true;
                }
            }
            return false;
        }
    }
}