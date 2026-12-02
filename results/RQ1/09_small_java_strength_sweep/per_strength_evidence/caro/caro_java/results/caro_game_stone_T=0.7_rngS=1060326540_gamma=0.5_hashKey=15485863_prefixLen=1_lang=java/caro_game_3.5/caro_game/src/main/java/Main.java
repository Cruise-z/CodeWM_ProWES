// src/main/java/Main.java

public class Main {

    public static void main(String[] args) {
        // Entry point for the application, can be used for no-op demonstration
        // In this case, it simply does nothing and returns without any side effects.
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
            if (winner != null || draw || row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
            } else if (history == size * size) {
                draw = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 0, 1) ||  // Horizontal
                   checkDirection(row, col, 1, 0) ||  // Vertical
                   checkDirection(row, col, 1, 1) ||  // Diagonal /
                   checkDirection(row, col, 1, -1);   // Diagonal \
        }

        private boolean checkDirection(int row, int col, int dr, int dc) {
            int count = 0;
            for (int r = row - dr * 4, c = col - dc * 4; r <= row + dr * 4 && c <= col + dc * 4; r += dr, c += dc) {
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                    if (++count == 5) {
                        return true;
                    }
                } else {
                    count = 0;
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
                throw new IndexOutOfBoundsException("Cell coordinates out of bounds");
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
    }
}