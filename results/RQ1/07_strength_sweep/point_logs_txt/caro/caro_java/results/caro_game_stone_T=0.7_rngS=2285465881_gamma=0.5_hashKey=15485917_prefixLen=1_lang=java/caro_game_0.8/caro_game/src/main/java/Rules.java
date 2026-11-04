/**
 * Rules class implements the core game rules for the Caro game.
 * This class validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within bounds and the cell is empty.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return True if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game after making a move.
     * This method checks all directions (horizontal, vertical, diagonal) 
     * for five consecutive pieces of the same player.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param player The player ID (1 or 2) who made the last move
     * @return True if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Update the board with the latest move
        board[row][col] = player;
        
        // Check all four directions: horizontal, vertical, and two diagonals
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal \
               checkDirection(row, col, player, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param player The player ID to check for
     * @param deltaRow Row increment for the direction
     * @param deltaCol Column increment for the direction
     * @return True if five consecutive pieces of the same player are found, false otherwise
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count includes the current piece
        
        // Check in positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param player The player ID to check for
     * @param deltaRow Row increment for the direction
     * @param deltaCol Column increment for the direction
     * @return Number of consecutive pieces in the given direction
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