// src/main/java/Main.java

public class Main {

    // A01 | Main | public static void main(String[] args) | Starts and returns without IO or GUI; may run a no-op demonstration; leaves no persistent global state.
    public static void main(String[] args) {
        // No-op demonstration, could potentially initialize a game instance but does nothing meaningful here as per protocol.
    }

    // A02 | Main.CaroGame | public CaroGame(int size) | Constructs a new game with a size x size board, all cells empty (' '), current player 'X', no winner, draw=false, history size 0. Throws IllegalArgumentException if size < 1.
    // A03 | Main.CaroGame | public int getSize() | Returns the board size provided in the constructor.
    // A04 | Main.CaroGame | public char getCurrentPlayer() | Returns 'X' or 'O' indicating the next player to act while the game is not terminal. After a terminal move, remains the mover (no toggle).
    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A06 | Main.CaroGame | public Character getWinner() | Returns Character.valueOf('X') or Character.valueOf('O') if a winner exists, otherwise null.
    // A07 | Main.CaroGame | public boolean isDraw() | Returns true if the board is full and there is no winner; otherwise false.
    // A08 | Main.CaroGame | public char getCell(int row, int col) | Returns the cell content at (row,col): 'X', 'O', or ' ' (space). Preconditions: 0 <= row,col < size; otherwise throws IndexOutOfBoundsException.
    // A09 | Main.CaroGame | public int getHistorySize() | Returns the count of successful moves applied since the last reset.
    // A10 | Main.CaroGame | public void reset() | Resets the game to initial state: empty board, current player 'X', winner null, draw=false, history size 0.

    public static class CaroGame {
        private static final char EMPTY_CELL = ' ';
        private static final char PLAYER_X = 'X';
        private static final char PLAYER_O = 'O';
        
        private int size;
        private char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int history;

        // Constructor
        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                java.util.Arrays.fill(row, EMPTY_CELL);
            }
            this.currentPlayer = PLAYER_X;
            this.winner = null;
            this.draw = false;
            this.history = 0;
        }

        // Getters
        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public int getHistorySize() {
            return history;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            validateBoundsAndEmpty(row, col, true);
            return board[row][col];
        }

        public Character getWinner() {
            return winner;
        }

        // Game mechanics

        // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
        public boolean play(int row, int col) {
            if (!validateBoundsAndEmpty(row, col, true) || isTerminal()) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWinningCondition(row, col, currentPlayer);
            checkDrawCondition();
            if (!isTerminal()) {
                togglePlayer();
            }
            return true;
        }

        // A10 | Main.CaroGame | public void reset() | Resets the game to initial state: empty board, current player 'X', winner null, draw=false, history size 0.
        public void reset() {
            for (char[] row : board) {
                java.util.Arrays.fill(row, EMPTY_CELL);
            }
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            history = 0;
        }

        // Helper functions

        private void validateBoundsAndEmpty(int row, int col, boolean throwException) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                if (throwException) {
                    throw new IndexOutOfBoundsException("Row or Column out of bounds");
                }
            }
        }

        private void checkWinningCondition(int row, int col, char player) {
            // Check horizontal line
            if (checkLine(row, col, 0, 1, player) ||
                // Check vertical line
                checkLine(row, col, 1, 0, player) ||
                // Check diagonal line \
                checkLine(row, col, 1, 1, player) ||
                // Check diagonal line /
                checkLine(row, col, 1, -1, player)) {
                    winner = player;
            }
        }

        private boolean checkLine(int row, int col, int rowIncrement, int colIncrement, char player) {
            for (int i = 0; i <= 4; i++) {
                int newRow = row + rowIncrement * i;
                int newCol = col + colIncrement * i;
                
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != player) {
                    break;
                }
                
                if (i == 4) {
                    return true;
                }
            }
            return false;
        }

        private void checkDrawCondition() {
            if (winner != null) {
                return;
            }
            if (history >= size * size) {
                this.draw = true;
            }
        }

        private void togglePlayer() {
            if (currentPlayer == PLAYER_X) {
                currentPlayer = PLAYER_O;
            } else {
                currentPlayer = PLAYER_X;
            }
        }

        private boolean isTerminal() {
            return winner != null || draw;
        }
    }
}