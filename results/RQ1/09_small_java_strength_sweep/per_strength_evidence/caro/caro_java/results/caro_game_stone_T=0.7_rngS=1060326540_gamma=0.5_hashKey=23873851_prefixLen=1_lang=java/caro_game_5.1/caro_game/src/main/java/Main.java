public class Main {

    public static void main(String[] args) {
        // No-operation demonstration entrypoint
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
            checkWinner(row, col, currentPlayer);
            checkDraw();
            if (winner == null && !draw) {
                togglePlayer();
            }
            return true;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        private void checkWinner(int row, int col, char player) {
            if (checkLine(row, col, 0, 1) ||    // Horizontal
                checkLine(row, col, 1, 0) ||    // Vertical
                checkLine(row, col, 1, 1) ||    // Diagonal /
                checkLine(row, col, 1, -1)) {   // Diagonal \
                this.winner = player;
            }
        }

        private boolean checkLine(int startX, int startY, int dx, int dy) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int x = startX + dx * i;
                int y = startY + dy * i;
                if (x >= 0 && x < size && y >= 0 && y < size && board[x][y] == currentPlayer) {
                    int chainLength = 0;
                    for (int j = 0; j < 5; j++) {
                        int xx = x + dx * j;
                        int yy = y + dy * j;
                        if (xx >= 0 && xx < size && yy >= 0 && yy < size && board[xx][yy] == currentPlayer) {
                            chainLength++;
                        } else {
                            break;
                        }
                    }
                    if (chainLength == 5) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void checkDraw() {
            if (history == size * size) {
                this.draw = true;
            }
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Cell index out of bounds");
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