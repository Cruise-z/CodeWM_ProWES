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
     * Checks if the last move resulted in a win for the specified player.
     * A win occurs when five consecutive symbols appear in a row, column, or diagonal.
     *
     * @param board The current game board state
     * @param lastRow The row index of the last move
     * @param lastCol The column index of the last move
     * @param symbol The symbol of the player who made the last move
     * @return true if the player with the given symbol has won, false otherwise
     */
    public boolean checkWinCondition(char[][] board, int lastRow, int lastCol, char symbol) {
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(board, lastRow, lastCol, symbol, 0, 1) ||   // Horizontal
               checkDirection(board, lastRow, lastCol, symbol, 1, 0) ||   // Vertical
               checkDirection(board, lastRow, lastCol, symbol, 1, 1) ||   // Diagonal \
               checkDirection(board, lastRow, lastCol, symbol, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * Counts consecutive symbols in the given direction from the last move position.
     *
     * @param board The current game board state
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param symbol The symbol to check for
     * @param deltaRow The row increment for the direction vector
     * @param deltaCol The column increment for the direction vector
     * @return true if there are 5 consecutive symbols in this direction, false otherwise
     */
    private boolean checkDirection(char[][] board, int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move itself
        
        // Check in the positive direction
        count += countInDirection(board, row, col, symbol, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(board, row, col, symbol, -deltaRow, -deltaCol);
        
        // Return true if we have 5 consecutive symbols
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive symbols in one direction.
     *
     * @param board The current game board state
     * @param row The starting row index
     * @param col The starting column index
     * @param symbol The symbol to count
     * @param deltaRow The row increment for the direction vector
     * @param deltaCol The column increment for the direction vector
     * @return The number of consecutive symbols found in this direction
     */
    private int countInDirection(char[][] board, int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        // Continue counting while we're within bounds and find matching symbols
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