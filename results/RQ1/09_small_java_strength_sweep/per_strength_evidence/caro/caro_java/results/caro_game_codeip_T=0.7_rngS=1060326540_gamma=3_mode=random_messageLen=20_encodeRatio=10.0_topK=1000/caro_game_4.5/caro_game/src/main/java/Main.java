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
            if (!validateMove(row, col)) {
                return false;
            }

            // Place the piece
            board[row][col] = currentPlayer;
            history++;

            // Check win / draw conditions
            if (checkWin(row, col)) {
                winner = Character.valueOf(currentPlayer);
                return true;
            }

            if (isBoardFull()) {
                draw = true;
            }

            // Toggle the player for the next move
            if (winner == null && !draw) {
                togglePlayer();
            }

            return true;
        }

        // Helper function to reset board and state
        public void reset() {
            for (char[] row : board) {
                java.util.Arrays.fill(row, EMPTY_CELL);
            }
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            history = 0;
        }

        // Helper function to check if the move is valid
        private boolean validateMove(int row, int col) {
            if (winner != null || draw) {
                return false;
            }
            validateBoundsAndEmpty(row, col, false);
            if (getCell(row, col) != EMPTY_CELL) {
                return false;
            }
            return true;
        }

        // Helper function to check if the game is a draw
        private boolean isBoardFull() {
            for (char[] row : board) {
                for (char cell : row) {
                    if (cell == EMPTY_CELL) {
                        return false;
                    }
                }
            }
            return true;
        }

        // Helper function to check if the last move is a win
        private boolean checkWin(int lastRow, int lastCol) {
            // Directions: horizontal (left, right), vertical(up, down), and two diagonal (left-down/right-up, left-up/right-down) 
            // Each represented as a pair of rowOffset and column Offset
            int[][] directions = {
                    {-1,  0}, {1,  0},
                    { 0, -1}, {0,  1},
                    {-1, -1}, {1,  1},
                    {-1,  1}, {1, -1},
            };
    
            for (int[] direction : directions) {
                char piece = currentPlayer;
                
                for (int i = Math.max(lastRow - 4 * Math.abs(direction[0]), 0), j = Math.max(lastCol - 4 * Math.abs(direction[1]), 0), count = 0; i <= getSize(); i += Math.abs(direction[0])) {
                    j += Math.abs(direction[1]); // Increment j based on the direction
                    
                    while (isValidCoordinate(i, j) && count < size && count < 5) {
                        if (getCell(i, j) != piece)
                            break;

                        // Increase count if the piece is the same as the player’s
                        count++;
                        
                        // Win if we have 5 pieces in line
                        if (count == 5) 
                            return true;
                            
                        // Update the row index according to the direction
                        i += Math.abs(direction[0]);
                        // Update the column index according to the direction
                        j += Math.abs(direction[1]);                        
                    }
                }
            }
    
            // Return whether we have found a win in any of the 8 directions checked
            return false;
        }


        // Helper function to check if the move is within valid boundaries and the cell is either not validated or is checked to be empty
        private void validateBoundsAndEmpty(int row, int col, boolean isEmptyCheckEnabled) {
            if (row < 0 || row >= size || col < 0 || col >= size)
                throw new IndexOutOfBoundsException("Row or Column index out of bounds");

            if(isEmptyCheckEnabled){
                char cellValue = getCell(row ,col);
                if(cellValue != EMPTY_CELL) 
                   throw new IllegalArgumentException(String.format("Cell (%d, %d) is already filled", row, col)); 
            }
        }


        // Helper function to check if the cell is within valid boundaries of board
        private boolean isValidCoordinate(int row, int col){
           if (row < 0 || row >= getSize()) return false;
           
           if(col <0 || col >= getSize()) return false;
           
          return true;
       }

       // Helper function to switch the player after each turn
       private void togglePlayer() {
            if (currentPlayer == PLAYER_X)
               currentPlayer = PLAYER_O;
            else
                currentPlayer = PLAYER_X;  
        }
        
    } // CaroGame

}  // Main