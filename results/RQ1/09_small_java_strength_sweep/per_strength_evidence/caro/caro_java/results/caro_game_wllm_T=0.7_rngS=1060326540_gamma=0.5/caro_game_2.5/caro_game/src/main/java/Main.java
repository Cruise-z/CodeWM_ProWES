
public class Main {
    public static void main(String[] args) {
        // No-op demonstration; may run a no-op demonstration; leaves no persistent global state.
    }

    public static class CaroGame {
        private int size;
        private char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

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
            this.historySize = 0;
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
            historySize++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
            } else if (isBoardFull()) {
                draw = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private boolean checkWin(int row, int col) {
            return checkLine(row, col, 0, 1) ||  // Horizontal
                   checkLine(row, col, 1, 0) ||  // Vertical
                   checkLine(row, col, 1, 1) ||  // Diagonal down-right
                   checkLine(row, col, 1, -1);   // Diagonal down-left
        }

        private boolean checkLine(int row, int col, int dr, int dc) {
            int count = 0;
            for (int r = row - dr * 4; r <= row + dr * 4; r += dr) {
                for (int c = col - dc * 4; c <= col + dc * 4; c += dc) {
                    if (r >= 0 && r < size && c >= 0 && c < size) {
                        int localCount = 0;
                        for (int i = 0; i < 5; i++) {
                            int rr = r + dr * i;
                            int cc = c + dc * i;
                            if (rr >= 0 && rr < size && cc >= 0 && cc < size && board[rr][cc] == currentPlayer) {
                                localCount++;
                            } else {
                                localCount = 0;
                            }
                            if (localCount == 5) {
                                return true;
                            }
                        }
                    }
                }
            }
            return false;
        }

        private boolean isBoardFull() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (board[i][j] == ' ') {
                        return false;
                    }
                }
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
                throw new IndexOutOfBoundsException("Cell index out of bounds");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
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
            historySize = 0;
        }
    }
}