/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     *
     * @param row the row position for the move
     * @param col the column position for the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game after making a move.
     *
     * @param row the row position where the last move was made
     * @param col the column position where the last move was made
     * @param player the player who made the move (1 or 2)
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        if (player != 1 && player != 2) {
            return false;
        }
        
        // Mark the position on the board
        board[row][col] = player;
        
        // Check all four directions: horizontal, vertical, diagonal \
/ up-right, diagonal down-left
        return checkDirection(row, col, 0, 1, player) ||  // Horizontal
               checkDirection(row, col, 1, 0, player) ||  // Vertical
               checkDirection(row, col, 1, 1, player) ||  // Diagonal up-right
               checkDirection(row, col, 1, -1, player);   // Diagonal down-left
    }
    
    /**
     * Helper method to check consecutive stones in a specific direction.
     *
     * @param row starting row position
     * @param col starting column position
     * @param deltaRow row increment for direction
     * @param deltaCol column increment for direction
     * @param player the player whose stones we're counting
     * @return true if five consecutive stones are found in the given direction
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current stone
        
        // Check in the positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, player);
        
        // Check in the negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, player);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param row starting row position
     * @param col starting column position
     * @param deltaRow row increment for direction
     * @param deltaCol column increment for direction
     * @param player the player whose stones we're counting
     * @return number of consecutive stones in the given direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, int player) {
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