/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board size - default is 15x15 */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array */
    private final int[][] board;
    
    /** The winning sequence length required to win */
    private static final int WIN_LENGTH = 5;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param row the row position to check
     * @param col the column position to check
     * @param player the player making the move (1 or 2)
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, int player) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // Check if player is valid (only 1 or 2)
        if (player != 1 && player != 2) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row the last move's row position
     * @param col the last move's column position
     * @param player the player to check for victory
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Validate player
        if (player != 1 && player != 2) {
            return false;
        }
        
        // Update board with the latest move
        board[row][col] = player;
        
        // Check all four directions: horizontal, vertical, diagonal up, diagonal down
        return checkDirection(row, col, player, 0, 1) || // Horizontal
               checkDirection(row, col, player, 1, 0) || // Vertical
               checkDirection(row, col, player, 1, 1) || // Diagonal down-right
               checkDirection(row, col, player, 1, -1);  // Diagonal down-left
    }
    
    /**
     * Helper method to check if there are enough consecutive stones in a given direction.
     * 
     * @param row the starting row position
     * @param col the starting column position
     * @param player the player to check for
     * @param deltaRow the row step in the direction to check
     * @param deltaCol the column step in the direction to check
     * @return true if there are enough consecutive stones to form a win, false otherwise
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        return count >= WIN_LENGTH;
    }
    
    /**
     * Helper method to count consecutive stones in a given direction.
     * 
     * @param row the starting row position
     * @param col the starting column position
     * @param player the player to check for
     * @param deltaRow the row step in the direction to check
     * @param deltaCol the column step in the direction to check
     * @return the number of consecutive stones found in that direction
     */
    private int countInDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == player) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
}