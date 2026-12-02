public class Main {

    public static void main(String[] args) {
        // No-op demonstration; can be used for testing or future enhancements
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
            if (row < 0 || row >= size || col < 0 || col >= size || winner != null || draw) {
                return false;
            }
            if (board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
            } else if (checkDraw()) {
                draw = true;
            } else {
                toggleCurrentPlayer();
            }
            return true;
        }

        private boolean checkWin(int row, int col) {
            return checkLine(row, col, 0, 1) ||  // Horizontal
                   checkLine(row, col, 1, 0) ||  // Vertical
                   checkLine(row, col, 1, 1) ||  // Diagonal /
                   checkLine(row, col, 1, -1);   // Diagonal \
        }

        private boolean checkLine(int startX, int startY, int dx, int dy) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int x = startX + dx * i;
                int y = startY + dy * i;
                if (x < 0 || x >= size || y < 0 || y >= size) {
                    continue;
                }
                if (board[x][y] == currentPlayer) {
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

        private boolean checkDraw() {
            return history == size * size;
        }

        private void toggleCurrentPlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException();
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