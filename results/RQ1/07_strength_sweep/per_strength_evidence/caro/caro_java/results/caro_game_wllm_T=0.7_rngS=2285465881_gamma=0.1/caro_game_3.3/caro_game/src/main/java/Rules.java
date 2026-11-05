/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles validation of moves and checking win conditions.
 */
public class Rules {
    
    /** The size of the game board. */
    private static final int BOARD_SIZE = 19;
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param board The current game board state
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(char[][] board, int row, int col) {
        // Check if row and column are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the specified player has won the game after placing a piece.
     * A player wins by getting five consecutive pieces in a row, column, or diagonal.
     *
     * @param board The current game board state
     * @param row The row index where the last piece was placed
     * @param col The column index where the last piece was placed
     * @param symbol The symbol ('X' or 'O') of the player who just made a move
     * @return true if the player with the given symbol has won, false otherwise
     */
    public boolean checkWinCondition(char[][] board, int row, int col, char symbol) {
        // Check all four directions: horizontal, vertical, and two diagonals
        return checkDirection(board, row, col, symbol, 0, 1) ||   // Horizontal
               checkDirection(board, row, col, symbol, 1, 0) ||   // Vertical
               checkDirection(board, row, col, symbol, 1, 1) ||   // Diagonal \
               checkDirection(board, row, col, symbol, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * Counts consecutive pieces of the same symbol in the given direction.
     *
     * @param board The current game board state
     * @param row The starting row index
     * @param col The starting column index
     * @param symbol The symbol to check for
     * @param deltaRow The row increment for each step in the direction
     * @param deltaCol The column increment for each step in the direction
     * @return true if there are 5 consecutive pieces of the specified symbol in this direction, false otherwise
     */
    private boolean checkDirection(char[][] board, int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the piece that was just placed
        
        // Check in the positive direction
        count += countInDirection(board, row, col, symbol, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(board, row, col, symbol, -deltaRow, -deltaCol);
        
        // If we have 5 or more consecutive pieces, the player has won
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     *
     * @param board The current game board state
     * @param row The starting row index
     * @param col The starting column index
     * @param symbol The symbol to count
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @return The number of consecutive pieces of the specified symbol in this direction
     */
    private int countInDirection(char[][] board, int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        // Continue counting while the positions are valid and contain the symbol
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == symbol) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
}