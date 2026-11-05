/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board size - default is 15x15 */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array */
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
     * @param row the row position to check
     * @param col the column position to check
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // Move is valid if it's within bounds and the position is empty
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param player the player ID (1 or 2) to check for victory
     * @param row the row position of the last move
     * @param col the column position of the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player, int row, int col) {
        // Place the player's stone temporarily on the board for checking
        board[row][col] = player;
        
        // Check all four directions: horizontal, vertical, diagonal up, diagonal down
        boolean horizontal = checkDirection(player, row, col, 0, 1);
        boolean vertical = checkDirection(player, row, col, 1, 0);
        boolean diagonalUp = checkDirection(player, row, col, -1, 1);
        boolean diagonalDown = checkDirection(player, row, col, 1, 1);
        
        // Revert the temporary stone placement
        board[row][col] = 0;
        
        // Player wins if they have five stones in a row in any direction
        return horizontal || vertical || diagonalUp || diagonalDown;
    }
    
    /**
     * Helper method to check if there are five consecutive stones in a given direction.
     * 
     * @param player the player ID to check for
     * @param row the starting row position
     * @param col the starting column position
     * @param deltaRow the row step for direction checking
     * @param deltaCol the column step for direction checking
     * @return true if there are five consecutive stones in that direction, false otherwise
     */
    private boolean checkDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countConsecutive(player, row, col, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countConsecutive(player, row, col, -deltaRow, -deltaCol);
        
        // Player wins if there are at least 5 stones in a line
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in a particular direction.
     * 
     * @param player the player ID to check for
     * @param row the starting row position
     * @param col the starting column position
     * @param deltaRow the row step for direction checking
     * @param deltaCol the column step for direction checking
     * @return the number of consecutive stones found in that direction
     */
    private int countConsecutive(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        // Continue while we're within board boundaries and find stones belonging to the same player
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