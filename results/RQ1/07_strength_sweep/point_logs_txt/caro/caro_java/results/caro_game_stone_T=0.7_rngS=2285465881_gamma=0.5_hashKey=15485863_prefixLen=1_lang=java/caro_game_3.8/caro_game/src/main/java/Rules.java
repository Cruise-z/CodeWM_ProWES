/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /**
     * Initializes the game rules with an empty board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game after making a move.
     *
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param player The player who made the last move (1 or 2)
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Update the board with the latest move
        board[row][col] = player;
        
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, 0, 1, player) ||  // Horizontal
               checkDirection(row, col, 1, 0, player) ||  // Vertical
               checkDirection(row, col, 1, 1, player) ||  // Diagonal /
               checkDirection(row, col, 1, -1, player);   // Diagonal \
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param player The player to check for
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current stone
        
        // Check in the positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, player);
        
        // Check in the negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, player);
        
        // A win occurs when there are 5 or more consecutive stones
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param player The player to check for
     * @return Number of consecutive stones in the specified direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
            if (board[r][c] == player) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
}