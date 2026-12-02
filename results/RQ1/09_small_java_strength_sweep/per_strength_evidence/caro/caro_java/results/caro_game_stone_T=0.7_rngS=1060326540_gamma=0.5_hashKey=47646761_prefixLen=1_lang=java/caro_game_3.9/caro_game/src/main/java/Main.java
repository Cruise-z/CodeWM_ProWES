public class Main {

    public static void main(String[] args) {
        // This method is intended to demonstrate the CaroGame, if needed.
        // Currently, it just returns without performing any action.
        // It is part of the public API, so it must be present.
        // Any demonstration or setup code must ensure that it cleans up after itself.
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
            this.historySize = 0;
        }

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                return false;
            }
            if (board[row][col] != ' ') {
                return false;
            }
            if (winner != null || draw) {
                return false;
            }

            board[row][col] = currentPlayer;
            historySize++;
            if (isWinningMove(row, col)) {
                winner = Character.valueOf(currentPlayer);
            } else if (isDraw()) {
                this.draw = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private boolean isWinningMove(int row, int col) {
            return checkHorizontal(row, col) || checkVertical(row, col) || checkDiagonalUp(row, col) || checkDiagonalDown(row, col);
        }

        private boolean checkHorizontal(int row, int col) {
            return checkSequence(row, col, 0, 1);
        }

        private boolean checkVertical(int row, int col) {
            return checkSequence(row, col, 1, 0);
        }

        private boolean checkDiagonalUp(int row, int col) {
            return checkSequence(row, col, -1, 1);
        }

        private boolean checkDiagonalDown(int row, int col) {
            return checkSequence(row, col, 1, 1);
        }

        private boolean checkSequence(int row, int col, int deltaRow, int deltaCol) {
            int inARowCount = 0;
            for (int i = -4; i <= 4; i++) {
                int r = row + i * deltaRow;
                int c = col + i * deltaCol;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                    inARowCount++;
                    if (inARowCount == 5) {
                        return true;
                    }
                } else {
                    inARowCount = 0;
                }
            }
            return false;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            if (winner != null) {
                return false;
            }
            for (char[] row : board) {
                for (char cell : row) {
                    if (cell == ' ') {
                        return false;
                    }
                }
            }
            return true;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Invalid board coordinates.");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            historySize = 0;
        }
    }
}