/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /**
     * Default constructor initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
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
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     * 
     * @return True if there's a winning condition, false otherwise
     */
    public boolean checkWinCondition() {
        // This is a simplified implementation
        // In a full implementation, this would check all directions for 5 in a row
        
        // For now, we'll just return false to indicate no win condition
        // A real implementation would check horizontal, vertical, and diagonal lines
        return false;
    }
    
    /**
     * Updates the board with a player's move.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param playerNumber The player number (1 or 2)
     * @return True if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int row, int col, int playerNumber) {
        if (isValidMove(row, col)) {
            board[row][col] = playerNumber;
            return true;
        }
        return false;
    }
    
    /**
     * Gets the current state of the board at a specific position.
     * 
     * @param row The row coordinate
     * @param col The column coordinate
     * @return The player number (1 or 2) if occupied, 0 if empty
     */
    public int getBoardState(int row, int col) {
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return -1; // Invalid position
        }
        return board[row][col];
    }
}