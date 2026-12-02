public class Main {

    public static void main(String[] args) {
        // No-op demonstration; can be extended for debugging or future enhancements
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
            this.history = 0;
        }

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWin(row, col);
            if (winner == null && history == size * size) {
                draw = true;
            }
            if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private void checkWin(int row, int col) {
            if (checkLine(row, col, 0, 1) || checkLine(row, col, 1, 0) || checkLine(row, col, 1, 1) || checkLine(row, col, 1, -1)) {
                winner = currentPlayer;
            }
        }

        private boolean checkLine(int row, int col, int dr, int dc) {
            int count = 1;
            for (int i = 1; i < 5; i++) {
                int newRow = row + dr * i;
                int newCol = col + dc * i;
                if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            for (int i = 1; i < 5; i++) {
                int newRow = row - dr * i;
                int newCol = col - dc * i;
                if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            return count >= 5;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Cell coordinates out of bounds");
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
    }
}