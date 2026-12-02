// src/main/java/Main.java

public class Main {

    public static void main(String[] args) {
        // No-op demonstration; can be extended for debugging if needed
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
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private void checkWinner(int lastRow, int lastCol) {
            int count = 0;

            // Check horizontal win
            count = checkLine(lastRow, lastCol, 0, 1);
            if (count >= 5) {
                winner = currentPlayer;
                return;
            }

            // Check vertical win
            count = checkLine(lastRow, lastCol, 1, 0);
            if (count >= 5) {
                winner = currentPlayer;
                return;
            }

            // Check diagonal win (top-left to bottom-right)
            count = checkLine(lastRow, lastCol, 1, 1);
            if (count >= 5) {
                winner = currentPlayer;
                return;
            }

            // Check diagonal win (top-right to bottom-left)
            count = checkLine(lastRow, lastCol, 1, -1);
            if (count >= 5) {
                winner = currentPlayer;
                return;
            }
        }

        private int checkLine(int row, int col, int rowDelta, int colDelta) {
            int count = 0;
            int playerChar = board[row][col];
            for (int i = -4; i <= 0; i++) {
                int newRow = row + rowDelta * i;
                int newCol = col + colDelta * i;
                if (isValidPosition(newRow, newCol) && board[newRow][newCol] == playerChar) {
                    int lineCount = 0;
                    for (int j = 0; j < 5; j++) {
                        int posRow = newRow + rowDelta * j;
                        int posCol = newCol + colDelta * j;
                        if (isValidPosition(posRow, posCol) && board[posRow][posCol] == playerChar) {
                            lineCount++;
                            if (lineCount == 5) {
                                return 5;
                            }
                        } else {
                            break;
                        }
                    }
                    count = Math.max(count, lineCount);
                }
            }
            return count;
        }

        private boolean isValidPosition(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size;
        }

        private void checkDraw() {
            draw = history == size * size && winner == null;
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
    }
}