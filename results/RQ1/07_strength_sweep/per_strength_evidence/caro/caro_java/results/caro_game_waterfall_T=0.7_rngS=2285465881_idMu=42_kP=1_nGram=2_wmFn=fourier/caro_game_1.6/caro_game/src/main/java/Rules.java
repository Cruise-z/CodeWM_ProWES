/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** 2D array representing the game board. */
    private final int[][] board;
    
    /** Current player turn (1 for Player 1, 2 for Player 2). */
    private int currentPlayer;
    
    /**
     * Constructor initializes the game board and sets the current player.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        this.currentPlayer = 1;
    }
    
    /**
     * Validates if a move is allowed at the specified coordinates.
     *
     * @param row the row coordinate to validate
     * @param col the column coordinate to validate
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
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // In a full implementation, this would check all possible winning lines
        // For now, we'll return false to indicate no win condition met
        return false;
    }
    
    /**
     * Updates the game board with a player's move.
     *
     * @param row the row coordinate where the move is made
     * @param col the column coordinate where the move is made
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        // Switch to the other player
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
        return true;
    }
    
    /**
     * Gets the current player's turn.
     *
     * @return the current player number (1 or 2)
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }
}