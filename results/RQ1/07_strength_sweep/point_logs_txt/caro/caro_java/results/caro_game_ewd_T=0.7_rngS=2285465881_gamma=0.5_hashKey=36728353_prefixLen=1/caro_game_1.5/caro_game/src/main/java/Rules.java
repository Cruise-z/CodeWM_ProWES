/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 19;
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * A move is valid if it's within the board boundaries and the position is empty.
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the move is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five of their stones in a row horizontally, vertically, or diagonally.
     *
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerId The ID of the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerId) {
        // Update the board with the latest move
        board[row][col] = playerId;
        
        // Check horizontal line
        if (checkDirection(row, col, 0, 1, playerId) >= 5) {
            return true;
        }
        
        // Check vertical line
        if (checkDirection(row, col, 1, 0, playerId) >= 5) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(row, col, 1, 1, playerId) >= 5) {
            return true;
        }
        
        // Check diagonal (top-right to bottom-left)
        if (checkDirection(row, col, 1, -1, playerId) >= 5) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check a specific direction for consecutive stones.
     *
     * @param row Starting row index
     * @param col Starting column index
     * @param deltaRow Row increment for direction
     * @param deltaCol Column increment for direction
     * @param playerId The ID of the player whose stones we're counting
     * @return Number of consecutive stones in the specified direction
     */
    private int checkDirection(int row, int col, int deltaRow, int deltaCol, int playerId) {
        int count = 1; // Count the current stone
        
        // Check forward direction
        int r = row + deltaRow;
        int c = col + deltaCol;
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE && 
               board[r][c] == playerId) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }
        
        // Check backward direction
        r = row - deltaRow;
        c = col - deltaCol;
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE && 
               board[r][c] == playerId) {
            count++;
            r -= deltaRow;
            c -= deltaCol;
        }
        
        return count;
    }
    
    /**
     * Checks if a move is valid without parameters (for compatibility with existing code).
     * This is a simplified version that always returns true for now.
     * 
     * @return true for now, but can be enhanced with actual validation logic
     */
    public boolean isValidMove() {
        // Placeholder for actual validation logic
        return true;
    }
    
    /**
     * Checks win condition without parameters (for compatibility with existing code).
     * This is a simplified version that always returns false for now.
     * 
     * @return false for now, but can be enhanced with actual win checking logic
     */
    public boolean checkWinCondition() {
        // Placeholder for actual win checking logic
        return false;
    }
}