/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The number of consecutive stones needed to win. */
    private static final int WIN_LENGTH = 5;

    /**
     * Validates if a move is valid according to the game rules.
     * A move is valid if it's within the board boundaries and the position is empty.
     *
     * @param board The current state of the game board
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int[][] board, int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }

    /**
     * Checks if the last move resulted in a win condition.
     * A player wins by getting five or more of their stones in a row horizontally,
     * vertically, or diagonally.
     *
     * @param board The current state of the game board
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param playerId The ID of the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int[][] board, int row, int col, int playerId) {
        // Check all four directions: horizontal, vertical, and two diagonals
        return checkDirection(board, row, col, playerId, 0, 1) ||   // Horizontal
               checkDirection(board, row, col, playerId, 1, 0) ||   // Vertical
               checkDirection(board, row, col, playerId, 1, 1) ||   // Diagonal /
               checkDirection(board, row, col, playerId, 1, -1);    // Diagonal \
    }

    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param board The current state of the game board
     * @param row The starting row coordinate
     * @param col The starting column coordinate
     * @param playerId The ID of the player to check
     * @param deltaRow The row increment for each step in the direction
     * @param deltaCol The column increment for each step in the direction
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int[][] board, int row, int col, int playerId, 
                                   int deltaRow, int deltaCol) {
        int count = 1; // Count includes the last move itself
        
        // Check in the positive direction
        count += countInDirection(board, row, col, playerId, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(board, row, col, playerId, -deltaRow, -deltaCol);
        
        return count >= WIN_LENGTH;
    }

    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param board The current state of the game board
     * @param row The starting row coordinate
     * @param col The starting column coordinate
     * @param playerId The ID of the player to check
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @return The number of consecutive stones in the specified direction
     */
    private int countInDirection(int[][] board, int row, int col, int playerId, 
                                int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        // Continue while we're within the board and find stones of the same player
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == playerId) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
}