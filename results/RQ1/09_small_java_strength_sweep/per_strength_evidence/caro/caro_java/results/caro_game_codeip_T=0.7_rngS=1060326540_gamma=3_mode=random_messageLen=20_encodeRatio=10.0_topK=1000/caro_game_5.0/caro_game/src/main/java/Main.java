// src/main/java/Main.java

public class Main {

    // A01 | Main | public static void main(String[] args) | Starts and returns without IO or GUI; may run a no-op demonstration; leaves no persistent global state.
    public static void main(String[] args) {
        // No-op demonstration, could potentially initialize a game instance but does nothing meaningful here as per protocol.
        // Example: CaroGame game = new CaroGame(10);
        // game.play(0, 0); game.play(1, 1);
        // This is just a placeholder, as per protocol, we do not perform IO operations here or change global state persistently.
    }

    // A02 | Main.CaroGame | public CaroGame(int size) | Constructs a new game with a size x size board, all cells empty (' '), current player 'X', no winner, draw=false, history size 0. Throws IllegalArgumentException if size < 1.
    // A03 | Main.CaroGame | public int getSize()
    // A04 | Main.CaroGame | public char getCurrentPlayer()
    // A05 | Main.CaroGame | public boolean play(int row, int col)
    // A06 | Main.CaroGame | public Character getWinner()
    // A07 | Main.CaroGame | public boolean isDraw()
    // A08 | Main.CaroGame | public char getCell(int row, int col)
    // A09 | Main.CaroGame | public int getHistorySize()
    // A10 | Main.CaroGame | public void reset()
    public static class CaroGame {
        private static final char EMPTY = ' ';
        private static final char PLAYER_X = 'X';
        private static final char PLAYER_O = 'O';
        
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
            for (char[] row : board) {
                for (int i = 0; i < row.length; i++) {
                    row[i] = EMPTY;
                }
            }
            this.currentPlayer = PLAYER_X;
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
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != EMPTY) {
                return false;
            }
            if (winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWinningCondition(row, col, currentPlayer);
            checkDrawCondition();
            if (winner != null) {
                return true;
            }
            currentPlayer = currentPlayer == PLAYER_X ? PLAYER_O : PLAYER_X; 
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
                throw new IndexOutOfBoundsException("Row or Column index out of bounds");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
        }

        public void reset() {
            for (char[] row : board) {
                for (int i = 0; i < row.length; i++) {
                    row[i] = EMPTY;
                }
            }
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            history = 0;
        }

        // Helper function to check winning condition
        private void checkWinningCondition(int row, int col, char player) {
            if (checkLine(row, col, player, 1, 0) ||
                checkLine(row, col, player, 0, 1) ||
                checkLine(row, col, player, 1, 1) ||
                checkLine(row, col, player, 1, -1)) {
                    winner = player;
            }
        }

        // Helper function to check draw condition
        private void checkDrawCondition() {
            if (winner != null) {
                return;
            }
            if (history >= (size * size)) {
                draw = true;
            }
        }

        // Helper function to check line for winning moves
        private boolean checkLine(int row, int col, char player, int rowDir, int colDir) {
            for (int i = Math.max(col - 4 * Math.abs(colDir), 0), j = Math.max(row - 4 * Math.abs(rowDir), 0), count = 0; i < size && j < size; i += Math.abs(colDir), j += Math.abs(rowDir), count=0) {
                while (isValidCell(i, j) && count < size && board[j + rowDir*count][i + colDir*count] == player) count++; // count how far the line has the same character
                if (count == 5) break;
            }
            return count >=5;
        }

        // Helper function to check if cell is valid
        private boolean isValidCell(int row, int col) {
            return (row>=0) && (row<size) && (col>=0) && (col<size);
        }
    }
}