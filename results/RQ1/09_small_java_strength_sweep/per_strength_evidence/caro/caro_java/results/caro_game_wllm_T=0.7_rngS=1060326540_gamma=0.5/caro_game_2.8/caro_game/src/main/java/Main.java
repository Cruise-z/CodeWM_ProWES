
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
            if (winner != null || row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (checkWin(row, col)) {
                winner = currentPlayer;
                draw = false;
            } else if (isBoardFull()) {
                draw = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        private boolean checkWin(int row, int col) {
            return checkLine(row, col, 0, 1) ||  // Horizontal check
                   checkLine(row, col, 1, 0) ||  // Vertical check
                   checkLine(row, col, 1, 1) ||  // Diagonal down-right check
                   checkLine(row, col, 1, -1);   // Diagonal down-left check
        }

        private boolean checkLine(int row, int col, int deltaRow, int deltaCol) {
            char player = board[row][col];
            int count = 0;
            for (int i = Math.max(0, row - 4 * deltaRow); i < Math.min(size, row + 4 * deltaRow + 1); i += deltaRow) {
                for (int j = Math.max(0, col - 4 * deltaCol); j < Math.min(size, col + 4 * deltaCol + 1); j += deltaCol) {
                    if (board[i][j] == player) {
                        count++;
                        if (count == 5) {
                            return true;
                        }
                    } else {
                        count = 0;
                    }
                }
            }
            return false;
        }

        private boolean isBoardFull() {
            return historySize == size * size;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Cell indices out of bounds");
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