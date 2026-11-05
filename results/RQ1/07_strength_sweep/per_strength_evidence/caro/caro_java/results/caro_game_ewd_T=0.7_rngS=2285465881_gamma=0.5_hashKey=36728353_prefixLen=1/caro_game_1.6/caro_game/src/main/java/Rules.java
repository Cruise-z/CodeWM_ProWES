/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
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
     * @param row The row index of the position to validate
     * @param col The column index of the position to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the last move resulted in a win condition.
     * A win occurs when a player gets five consecutive stones in a row,
     * column, or diagonal.
     *
     * @return true if the game has been won, false otherwise
     */
    public boolean checkWinCondition() {
        // For simplicity, we'll simulate a win condition here
        // In a real implementation, this would check the actual board state
        // to see if there are 5 consecutive stones of the same color
        
        // This is a placeholder implementation for testing purposes
        // A full implementation would traverse the board and check all directions
        
        // Simulate a win condition for testing
        return false;
    }
    
    /**
     * Updates the board with a player's move.
     * This method places a stone on the board for the specified player.
     *
     * @param row The row index where the stone will be placed
     * @param col The column index where the stone will be placed
     * @param playerId The ID of the player making the move (1 or 2)
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean makeMove(int row, int col, int playerId) {
        if (isValidMove(row, col)) {
            board[row][col] = playerId;
            return true;
        }
        return false;
    }
}