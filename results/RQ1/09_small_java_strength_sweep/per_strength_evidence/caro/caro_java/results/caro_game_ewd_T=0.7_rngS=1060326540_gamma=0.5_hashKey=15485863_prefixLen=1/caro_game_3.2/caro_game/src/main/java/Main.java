// src/main/java/Main.java

public class Main {

    public static void main(String[] args) {
        // No-op demonstration; can leave no persistent global state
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWinner(row, col);
            checkDraw();
            if (winner == null) {
                togglePlayer();
            }
            return true;
        }

        private void checkWinner(int lastRow, int lastCol) {
            int[][] directions = {{1, 0}, {0, 1}, {1, 1}, {1, -1}};
            for (int[] direction : directions) {
                if (countConsecutive(lastRow, lastCol, direction[0], direction[1]) >= 5) {
                    winner = Character.valueOf(currentPlayer);
                    return;
                }
            }
        }

        private int countConsecutive(int row, int col, int rowDelta, int colDelta) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + rowDelta * i;
                int c = col + colDelta * i;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                    int tempCount = 0;
                    for (int j = 0; j < 5; j++) {
                        int rr = r + rowDelta * j;
                        int cc = c + colDelta * j;
                        if (rr >= 0 && rr < size && cc >= 0 && cc < size && board[rr][cc] == currentPlayer) {
                            tempCount++;
                        } else {
                            break;
                        }
                    }
                    count = Math.max(count, tempCount);
                }
            }
            return count;
        }

        private void checkDraw() {
            if (history == size * size) {
                draw = true;
            }
        }

        private void togglePlayer() {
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
                throw new IndexOutOfBoundsException("Coordinates out of board bounds");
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