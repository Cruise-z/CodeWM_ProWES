/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board size - default is 19x19 */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array */
    private final int[][] board;
    
    /**
     * Constructs a new Rules instance and initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * 
     * @param row the row index of the move
     * @param col the column index of the move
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
        
        // Check if player is valid (1 or 2)
        if (player != 1 && player != 2) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @param player the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check all four directions: horizontal, vertical, diagonal (top-left to bottom-right), 
        // and diagonal (top-right to bottom-left)
        return checkDirection(row, col, player, 0, 1) || // Horizontal
               checkDirection(row, col, player, 1, 0) || // Vertical
               checkDirection(row, col, player, 1, 1) || // Diagonal \
               checkDirection(row, col, player, 1, -1);  // Diagonal /
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     * 
     * @param row the starting row index
     * @param col the starting column index
     * @param player the player to check for
     * @param deltaRow the row increment for the direction
     * @param deltaCol the column increment for the direction
     * @return true if a winning line is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move
        
        // Check in positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        // If 5 or more consecutive pieces are found, player wins
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param row the starting row index
     * @param col the starting column index
     * @param player the player to check for
     * @param deltaRow the row increment for the direction
     * @param deltaCol the column increment for the direction
     * @return the number of consecutive pieces found in that direction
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
    
    /**
     * Places a move on the board for the specified player.
     * 
     * @param row the row index of the move
     * @param col the column index of the move
     * @param player the player making the move
     */
    public void placeMove(int row, int col, int player) {
        if (isValidMove(row, col, player)) {
            board[row][col] = player;
        }
    }
}