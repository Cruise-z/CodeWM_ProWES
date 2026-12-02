public class Main {

    static void main(String[] args) {
        // No-op demonstration
    }

    public static class CaroGame {
        // Constants
        private static final char EMPTY Cell = ' ';
        private static final char PLAYER_X = 'X';
        private static final char PLAYER_O = 'O';
        
        // State variables
        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

        // Constructor
        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0");
            }

            this.size = size;
            this.board = new char[size][size];
            this.currentPlayer = PLAYER_X;
            this.winner = null;
            this.draw = false;
            this.historySize = 0;
            this.reset();
        }

        // Public API methods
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

            if (board[row][col] != EMPTY_CELL) {
                return false;
            }

            if (winner != null) {
                return false;
            }

            board[row][col] = currentPlayer;
            historySize++;
            
            if (checkWin(row, col, currentPlayer)) {
                this.winner = currentPlayer;
            } else if (isBoardFull()) {
                this.draw = true;
            } else {
                toggleCurrentPlayer();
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
                throw new IndexOutOfBoundsException("Coordinates out of board bounds.");
            }

            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            this.winner = null;
            this.draw = false;
            this.historySize = 0;
            this.currentPlayer = PLAYER_X;
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = EMPTY_CELL;
                }
            }
        }

        // Helper methods
        private void toggleCurrentPlayer() {
            currentPlayer = (currentPlayer == PLAYER_X ? PLAYER_O : PLAYER_X);
        }

        private boolean isBoardFull() {
            return historySize == size * size;
        }

        private boolean checkWin(int row, int col, char player) {
            return checkLine(row, col, -1, -1, player) ||
                   checkLine(row, col, -1, 0, player) ||
                   checkLine(row, col, -1, 1, player) ||
                   checkLine(row, col, 0, -1, player) ||
                   checkLine(row, col, 0, 0, player) || // Redundant as we don't need self
                   checkLine(row, col, 0, 1, player) ||
                   checkLine(row, col, 1, -1, player) ||
                   checkLine(row, col, 1, 0, player) ||
                   checkLine(row, col, 1, 1, player);
        }

        private boolean checkLine(int startX, int startY, int dx, int dy, char player) {
            int count = 0;
            int x = startX, y = startY, consecutiveCells = 0;
            char lastSeen = player;

            do {
                count = (board[x][y] != EMPTY_CELL && board[x][y] != EMPTY_CELL && board[x][y] == lastSeen) ?
                          count + 1 : 0;
                
                consecutiveCells = (count == 5) ?
                                   consecutiveCells :
                                   consecutiveCells;

                lastSeen = board[x][y];

                x -= dx;
                y -= dy;

                if (x < 0 || x >= size || y < 0 || y >= size)
                    break;
            } while (true);

            return consecutiveCells == 5; 
        }

    }

}