/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /**
     * Constructor initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param move An array representing the move coordinates [row, column]
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int[] move) {
        // Check if move is null
        if (move == null) {
            return false;
        }
        
        // Check if move has exactly 2 elements
        if (move.length != 2) {
            return false;
        }
        
        int row = move[0];
        int col = move[1];
        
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
     * Checks if a player has won the game.
     * 
     * @return true if a player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // In a full implementation, this would check for five consecutive pieces
        // For now, we'll return false as a placeholder
        // A real implementation would scan the board for winning patterns
        
        // This is a simplified check - in practice, this would be more complex
        return false;
    }
    
    /**
     * Updates the board with a player's move.
     * 
     * @param move An array representing the move coordinates [row, column]
     * @param playerId The ID of the player making the move (1 or 2)
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean makeMove(int[] move, int playerId) {
        if (!isValidMove(move)) {
            return false;
        }
        
        int row = move[0];
        int col = move[1];
        
        board[row][col] = playerId;
        return true;
    }
    
    /**
     * Gets the current state of the board.
     * 
     * @return A 2D array representing the current board state
     */
    public int[][] getBoard() {
        return board;
    }
}