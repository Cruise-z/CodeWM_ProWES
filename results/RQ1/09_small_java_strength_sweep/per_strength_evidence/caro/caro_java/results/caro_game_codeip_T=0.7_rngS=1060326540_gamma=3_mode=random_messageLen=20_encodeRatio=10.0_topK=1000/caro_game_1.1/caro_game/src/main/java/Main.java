public class Main {

    // Public static nested class representing the Caro game
    public static class CaroGame {
        // Private fields representing the game state
        private int size;
        private char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int history;

        // Constructor initializes the game with given size
        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0");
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

        // Returns the size of the board
        public int getSize() {
            return size;
        }

        // Returns the current player
        public char getCurrentPlayer() {
            return currentPlayer;
        }

        // Attempts to place the current player's stone at (row, col)
        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ') {
                return false;
            }
            if (winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWin(row, col);
            checkDraw();
            if (winner == null) {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
            return true;
        }

        // Checks for a win starting from the last placed stone
        private void checkWin(int row, int col) {
            if (checkDirection(row, col, 1, 0) || checkDirection(row, col, 0, 1) ||
                checkDirection(row, col, 1, 1) || checkDirection(row, col, 1, -1)) {
                winner = Character.valueOf(currentPlayer);
            }
        }

        // Helper method to check win in a specific direction
        private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
            int count = 1;
            for (int i = 1; i < 5; i++) {
                int newRow = row + deltaRow * i;
                int newCol = col + deltaCol * i;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size ||
                    board[newRow][newCol] != currentPlayer) {
                    break;
                }
                count++;
            }
            for (int i = 1; i < 5; i++) {
                int newRow = row - deltaRow * i;
                int newCol = col - deltaCol * i;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size ||
                    board[newRow][newCol] != currentPlayer) {
                    break;
                }
                count++;
            }
            return count >= 5;
        }

        // Checks for a draw condition
        private void checkDraw() {
            if (history == size * size && winner == null) {
                draw = true;
            }
        }

        // Returns the winner of the game
        public Character getWinner() {
            return winner;
        }

        // Returns whether the game is a draw
        public boolean isDraw() {
            return draw;
        }

        // Returns the content of a specific cell
        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Cell index out of bounds");
            }
            return board[row][col];
        }

        // Returns the number of successful moves made
        public int getHistorySize() {
            return history;
        }

        // Resets the game to its initial state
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

    // Main entry point, performs no IO or GUI operations
    public static void main(String[] args) {
        // No-op demonstration, can be expanded for future features
    }
}