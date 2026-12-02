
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || winner != null || draw) {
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

        private boolean checkWin(int row, int col) {
            char player = board[row][col];
            return checkDirection(row, col, 0, 1) || // Horizontal
                   checkDirection(row, col, 1, 0) || // Vertical
                   checkDirection(row, col, 1, 1) || // Diagonal \
                   checkDirection(row, col, 1, -1);  // Diagonal /
        }

        private boolean checkDirection(int row, int col, int rowDelta, int colDelta) {
            char player = board[row][col];
            int count = 1;
            for (int i = 1; i < 5; i++) {
                int newRow = row + i * rowDelta;
                int newCol = col + i * colDelta;
                if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == player) {
                    count++;
                } else {
                    break;
                }
            }
            for (int i = 1; i < 5; i++) {
                int newRow = row - i * rowDelta;
                int newCol = col - i * colDelta;
                if (newRow >= 0 && newRow < size && newCol >= 0 && newCol < size && board[newRow][newCol] == player) {
                    count++;
                } else {
                    break;
                }
            }
            return count >= 5;
        }
    }
}