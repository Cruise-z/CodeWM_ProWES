
public class Main {

    public static void main(String[] args) {
        // No IO or GUI; may run a no-op demonstration; leaves no persistent global state.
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkForWin(row, col);
            if (winner == null && history == size * size) {
                draw = true;
            }
            if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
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
                throw new IndexOutOfBoundsException("Invalid row or column index");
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

        private void checkForWin(int row, int col) {
            char player = board[row][col];
            if (checkDirection(row, col, 1, 0, player) || checkDirection(row, col, 0, 1, player) ||
                checkDirection(row, col, 1, 1, player) || checkDirection(row, col, 1, -1, player)) {
                winner = player;
            }
        }

        private boolean checkDirection(int row, int col, int rowStep, int colStep, char player) {
            for (int i = 0; i < 4; i++) {
                int newRow = row - i * rowStep;
                int newCol = col - i * colStep;
                boolean validSequence = true;
                for (int j = 0; j < 5; j++) {
                    int checkRow = newRow + j * rowStep;
                    int checkCol = newCol + j * colStep;
                    if (checkRow < 0 || checkRow >= size || checkCol < 0 || checkCol >= size || board[checkRow][checkCol] != player) {
                        validSequence = false;
                        break;
                    }
                }
                if (validSequence) {
                    return true;
                }
            }
            return false;
        }
    }
}