
public class Main {

    static class CaroGame {
        private final int size;
        private final char[][] board;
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
            if (row < 0 || row >= size || col < 0 || col >= size || winner != null) {
                return false;
            }
            if (board[row][col] != ' ') {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (isWinningMove(row, col)) {
                winner = Character.valueOf(currentPlayer);
            } else if (isDraw()) {
                this.draw = true;
            } else {
                currentPlayer = currentPlayer == 'X' ? 'O' : 'X';
            }
            return true;
        }

        private boolean isWinningMove(int row, int col) {
            // Check horizontally
            if (isWinningDirection(row, col, 0, 1)) {
                return true;
            }
            // Check vertically
            if (isWinningDirection(row, col, 1, 0)) {
                return true;
            }
            // Check diagonal (bottom-left to top-right)
            if (isWinningDirection(row, col, 1, 1)) {
                return true;
            }
            // Check diagonal (bottom-right to top-left)
            if (isWinningDirection(row, col, 1, -1)) {
                return true;
            }
            return false;
        }

        private boolean isWinningDirection(int row, int col, int deltaR, int deltaC) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {  // Look 5 places back and forth along direction
                int r = row + i * deltaR;
                int c = col + i * deltaC;
                int inRowCount = 0;

                for (; inRowCount < 5 && r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer;
                     r += deltaR, c += deltaC, inRowCount++) ;

                if (inRowCount == 5) return true;
            }
            return false;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            for (int i = 0; i < size && !this.draw; i++) {
                for (int j = 0; j < size && !this.draw; j++) {
                    if (board[i][j] == ' ') {
                        return false;
                    }
                }
            }
            return true;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException(
                        "Row or Column index " + row + "," + col + ", is out of the board bounds.");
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

    public static void main(String[] args) {
        // NO-OP demonstration (can remain empty as per the requirement)
        System.out.println("Caro Game initialized.");
    }
}