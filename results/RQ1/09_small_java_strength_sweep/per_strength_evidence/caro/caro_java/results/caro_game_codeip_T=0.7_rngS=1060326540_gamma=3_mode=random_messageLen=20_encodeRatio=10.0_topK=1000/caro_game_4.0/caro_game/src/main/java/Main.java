// src/main/java/Main.java

public class Main {

    // A01 | Main | public static void main(String[] args) | Starts and returns without IO or GUI; may run a no-op demonstration; leaves no persistent global state.
    public static void main(String[] args) {
        // No-op demonstration, could potentially initialize a game instance but does nothing meaningful here as per requirement
    }

    // A02 | Main.CaroGame | public CaroGame(int size) | Constructs a new game with a size x size board, all cells empty (' '), current player 'X', no winner, draw=false, history size 0. Throws IllegalArgumentException if size < 1.
    // A03 | Main.CaroGame | public int getSize() | Returns the board size provided in the constructor.
    // A04 | Main.CaroGame | public char getCurrentPlayer() | Returns 'X' or 'O' indicating the next player to act while the game is not terminal. After a terminal move, remains the mover (no toggle).
    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col). Returns true iff 0 <= row,col < size, cell empty, and the game is not over; on success writes the symbol, increments history size, checks win/draw; if terminal, currentPlayer remains the mover; otherwise toggles to the other player. Returns false and leaves state unchanged on invalid.
    // A06 | Main.CaroGame | public Character getWinner() | Returns Character.valueOf('X') or Character.valueOf('O') if a winner exists, otherwise null.
    // A07 | Main.CaroGame | public boolean isDraw() | Returns true if the board is full and there is no winner; otherwise false.
    // A08 | Main.CaroGame | public char getCell(int row, int col) | Returns the cell content at (row,col): 'X', 'O', or ' ' (space). Preconditions: 0 <= row,col < size; otherwise throws IndexOutOfBoundsException.
    // A09 | Main.CaroGame | public int getHistorySize() | Returns the count of successful moves applied since the last reset.
    // A10 | Main.CaroGame | public void reset() | Resets the game to initial state: empty board, current player 'X', winner null, draw=false, history size 0.

    public static class CaroGame {
        private static final char EMPTY = ' ';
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
                throw new IllegalArgumentException("Board size must be greater than 0.");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                java.util.Arrays.fill(row, EMPTY);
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

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Row or column is out of bounds");
            }
            return board[row][col];
        }

        public boolean isDraw() {
            return draw;
        }

        public Character getWinner() {
            return winner;
        }

        // Methods

        // A05 | Main.CaroGame | public boolean play(int row, int col)
        public boolean play(int row, int col) {
            if (winner != null || draw || row < 0 || row >= size || col < 0 || col >= size || board[row][col] != EMPTY) {
                return false;
            }

            // Place stone and increment history size
            board[row][col] = currentPlayer;
            history++;

            // Check win/draw conditions
            if (checkWin(row, col)) {
                winner = Character.valueOf(currentPlayer);
                return true;
            }

            if (isBoardFull()) {
                draw = true;
            }

            // Toggle player for next move
            if (!draw && winner == null) {
                togglePlayer();
            }

            return true;
        }

        // A10 | Main.CaroGame | public void reset()
        public void reset() {
            for (char[] row : board) {
                java.util.Arrays.fill(row, EMPTY);
            }
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            history = 0;
        }

        // Helper Methods

        // Check if the game is a draw
        private boolean isBoardFull() {
            for (char[] row : board) {
                for (char cell : row) {
                    if (cell == EMPTY) {
                        return false;
                    }
                }
            }
            return true;
        }

        // Toggle the current player between X and O
        private void togglePlayer() {
            if (currentPlayer == PLAYER_X) {
                currentPlayer = PLAYER_O;
            } else {
                currentPlayer = PLAYER_X;
            }
        }

        // Check if there is a winner from the last move
        private boolean checkWin(int row, int col) {
            // Check horizontal line
            if (checkLine(row, col, 0, 1) ||
                // Check vertical line
                checkLine(row, col, 1, 0) ||
                // Check diagonal line from bottom-left to upper-right
                checkLine(row, col, -1, 1) ||
                // Check diagonal line from bottom-right to upper-left
                checkLine(row, col, 1, 1)) {
                return true;
            }
            return false;
        }

        // Check a line for a win starting from the last move
        private boolean checkLine(int row, int col, int deltaRow, int deltaCol) {
            int count = 1; // Starting from the last move
            // Check in forward direction
            count += countMatches(row, col, deltaRow, deltaCol);
            // Check in reverse direction
            count += countMatches(row, col, -deltaRow, -deltaCol);
            
            // Win if 5 consecutive marks found
            return count >= 5;
        }

        // Helper to check and count matches in a given direction
        private int countMatches(int row, int col, int deltaRow, int deltaCol) {
            int count = 0;
            for (int i = 1; i <= 4; i++) {
                int newRow = row + deltaRow * i;
                int newCol = col + deltaCol * i;
                
                if (isValidCell(newRow, newCol) && board[newRow][newCol] == currentPlayer) {
                    count++;
                } else {
                    break;
                }
            }
            return count;
        }

        // Helper to check if the cell is within board boundaries
        private boolean isValidCell(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size;
        }
    }
}