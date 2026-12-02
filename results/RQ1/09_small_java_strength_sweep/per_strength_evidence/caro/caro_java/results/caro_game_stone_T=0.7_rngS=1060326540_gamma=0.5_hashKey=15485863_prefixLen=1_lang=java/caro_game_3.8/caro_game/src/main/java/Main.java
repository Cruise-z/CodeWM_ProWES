// src/main/java/Main.java

public class Main {

    public static void main(String[] args) {
        // Entry point that does nothing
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
            if (winner != null || draw || row < 0 || col < 0 || row >= size || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWin(row, col);
            if (winner == null && history == size * size) {
                draw = true;
            } else if (winner == null) {
                togglePlayer();
            }
            return true;
        }

        private void checkWin(int lastRow, int lastCol) {
            if (checkLine(lastRow, lastCol, 0, 1) ||  // Horizontal
                checkLine(lastRow, lastCol, 1, 0) ||  // Vertical
                checkLine(lastRow, lastCol, 1, 1) ||  // Diagonal /
                checkLine(lastRow, lastCol, 1, -1)) {   // Anti-diagonal \
                winner = Character.valueOf(currentPlayer);
            }
        }

        private boolean checkLine(int lastRow, int lastCol, int rowDelta, int colDelta) {
            int count = 0;
            char player = board[lastRow][lastCol];

            for (int rowOffset = -4; rowOffset <= 0; rowOffset++) {
                int row = lastRow + rowOffset * rowDelta;
                int col = lastCol + rowOffset * colDelta;
                if (isValidPosition(row, col) && board[row][col] == player) {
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

        private boolean isValidPosition(int row, int col) {
            return row >= 0 && col >= 0 && row < size && col < size;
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
            if (row < 0 || col < 0 || row >= size || col >= size) {
                throw new IndexOutOfBoundsException("Invalid board indices");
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