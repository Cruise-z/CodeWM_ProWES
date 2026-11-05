/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board size (19x19 is standard for Caro). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Checks if a move is valid according to Caro game rules.
     * 
     * @param row the row position of the move
     * @param col the column position of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // If all checks pass, the move is valid
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     * 
     * @param row the row position of the last move
     * @param col the column position of the last move
     * @param playerId the ID of the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerId) {
        // Check horizontal, vertical, and diagonal lines for five consecutive stones
        return checkDirection(row, col, playerId, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerId, 1, 0) ||   // Vertical
               checkDirection(row, col, playerId, 1, 1) ||   // Diagonal \
               checkDirection(row, col, playerId, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check if there are five consecutive stones in a given direction.
     * 
     * @param row the starting row position
     * @param col the starting column position
     * @param playerId the ID of the player to check for
     * @param deltaRow the row step in the direction to check
     * @param deltaCol the column step in the direction to check
     * @return true if there are five consecutive stones in that direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 1; // Count the current stone
        
        // Check in the positive direction
        count += countConsecutive(row, col, playerId, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countConsecutive(row, col, playerId, -deltaRow, -deltaCol);
        
        // If there are 5 or more consecutive stones, the player wins
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in a particular direction.
     * 
     * @param row the starting row position
     * @param col the starting column position
     * @param playerId the ID of the player to check for
     * @param deltaRow the row step in the direction to check
     * @param deltaCol the column step in the direction to check
     * @return the number of consecutive stones found in that direction
     */
    private int countConsecutive(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        // Continue while we're within the board and the stones match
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