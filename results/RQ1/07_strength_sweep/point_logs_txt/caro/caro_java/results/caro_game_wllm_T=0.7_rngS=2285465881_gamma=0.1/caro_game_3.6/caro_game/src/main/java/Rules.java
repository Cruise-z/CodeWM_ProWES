/**
 * Rules class encapsulates the game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board. */
    private static final int BOARD_SIZE = 19;
    
    /**
     * Validates if a move is valid according to the game rules.
     * A move is valid if it's within the board boundaries and the position is empty.
     *
     * @param board The current state of the game board
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(char[][] board, int row, int col) {
        // Check if the move is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their symbols in a row horizontally, vertically, or diagonally.
     *
     * @param board The current state of the game board
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param symbol The symbol of the player who made the last move
     * @return true if the player with the given symbol has won, false otherwise
     */
    public boolean checkWinCondition(char[][] board, int row, int col, char symbol) {
        // Check all four directions: horizontal, vertical, diagonal up-left to down-right,
        // and diagonal up-right to down-left
        return checkDirection(board, row, col, symbol, 0, 1) || // Horizontal
               checkDirection(board, row, col, symbol, 1, 0) || // Vertical
               checkDirection(board, row, col, symbol, 1, 1) || // Diagonal \
               checkDirection(board, row, col, symbol, 1, -1);  // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * Counts consecutive symbols in the given direction from the specified position.
     *
     * @param board The current state of the game board
     * @param row The starting row index
     * @param col The starting column index
     * @param symbol The symbol to check for
     * @param deltaRow The row increment for the direction
     * @param deltaCol The column increment for the direction
     * @return true if there are 5 consecutive symbols in the specified direction, false otherwise
     */
    private boolean checkDirection(char[][] board, int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the current position
        
        // Check in the positive direction
        count += countInDirection(board, row, col, symbol, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(board, row, col, symbol, -deltaRow, -deltaCol);
        
        // If there are 5 or more consecutive symbols, the player has won
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive symbols in a specific direction.
     *
     * @param board The current state of the game board
     * @param row The starting row index
     * @param col The starting column index
     * @param symbol The symbol to count
     * @param deltaRow The row increment for the direction
     * @param deltaCol The column increment for the direction
     * @return The number of consecutive symbols in the specified direction
     */
    private int countInDirection(char[][] board, int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        // Continue counting while the symbols match and we're within the board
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