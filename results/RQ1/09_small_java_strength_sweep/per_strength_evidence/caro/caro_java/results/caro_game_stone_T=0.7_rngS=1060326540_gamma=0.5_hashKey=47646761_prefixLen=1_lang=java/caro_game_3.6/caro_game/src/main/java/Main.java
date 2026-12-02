public class Main {

    public static void main(String[] args) {
        // No-op demonstration; leaves no persistent global state.
    }

    public static class CaroGame {
        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int history;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0.");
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
            if (row < 0 || row >= size || col < 0 || col >= size || winner != null || draw || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWin(row, col);
            if (winner == null && isDraw()) {
                this.draw = true;
            } else if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private void checkWin(int row, int col) {
            char symbol = board[row][col];
            if (checkHorizontal(row, symbol) || checkVertical(col, symbol) || checkDiagonalUpLeft(row, col, symbol) || checkDiagonalDownLeft(row, col, symbol)) {
                this.winner = Character.valueOf(symbol);
            }
        }

        private boolean checkHorizontal(int row, char symbol) {
            int count = 0;
            for (int i = 0; i < size; i++) {
                if (board[row][i] == symbol) {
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

        private boolean checkVertical(int col, char symbol) {
            int count = 0;
            for (int i = 0; i < size; i++) {
                if (board[i][col] == symbol) {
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

        private boolean checkDiagonalUpLeft(int row, int col, char symbol) {
            int r = row + 4, c = col - 4;
            int min = Math.min(Math.min(row, c), 4);
            r -= min;
            c += min;
            int max = Math.max(Math.min(row + 5, c + 5, size - 1), size - 5);
            int count = 0;
            for (; r <= max && c <= max; r++, c++) {
                if (board[r][c] == symbol) {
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

        private boolean checkDiagonalDownLeft(int row, int col, char symbol) {
            int r = row - 4, c = col - 4;
            int min = Math.min(Math.min(row, c), 4);
            r += min;
            c += min;
            int max = Math.max(Math.min(row + 5, c + 5, size - 1), size - 5);
            int count = 0;
            for (; r >= min && c <= max; r--, c++) {
                if (board[r][c] == symbol) {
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

        private boolean isDraw() {
            return history == size * size;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Invalid row or column index.");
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
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.history = 0;
        }
    }
}