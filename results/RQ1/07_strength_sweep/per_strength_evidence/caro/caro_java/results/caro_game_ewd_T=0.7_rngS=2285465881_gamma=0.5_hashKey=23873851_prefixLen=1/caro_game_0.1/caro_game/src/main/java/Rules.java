/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within board boundaries and the cell is empty.
     *
     * @param row The row index of the position to validate
     * @param col The column index of the position to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty (0 represents an empty cell)
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five of their pieces in a row horizontally, vertically, or diagonally.
     *
     * @return true if there's a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns on the board
        // This is a simplified implementation focusing on the core rule
        // In a full implementation, this would check all directions and positions
        
        // For now, we'll simulate a win condition check
        // A real implementation would iterate through the board and check for sequences
        return false; // Placeholder - actual implementation would be more complex
    }
    
    /**
     * Places a player's piece on the board at the specified position.
     * This method assumes the move has already been validated.
     *
     * @param row The row index where the piece should be placed
     * @param col The column index where the piece should be placed
     * @param playerId The ID of the player placing the piece (1 or 2)
     */
    public void placePiece(int row, int col, int playerId) {
        board[row][col] = playerId;
    }
}