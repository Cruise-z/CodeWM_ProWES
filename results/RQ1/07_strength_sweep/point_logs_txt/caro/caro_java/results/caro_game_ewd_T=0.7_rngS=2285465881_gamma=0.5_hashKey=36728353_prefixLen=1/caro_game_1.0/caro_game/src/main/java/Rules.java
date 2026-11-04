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
        // Initialize board with 0s (empty positions)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = 0;
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row The row coordinate of the move.
     * @param col The column coordinate of the move.
     * @return true if the move is valid, false otherwise.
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
     * Checks if the game has been won by a player.
     * A player wins by getting five consecutive stones in a row, column, or diagonal.
     *
     * @return true if a win condition is met, false otherwise.
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns on the board
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] != 0) {
                    int player = board[i][j];
                    
                    // Check horizontal
                    if (j <= BOARD_SIZE - 5) {
                        if (board[i][j+1] == player && 
                            board[i][j+2] == player && 
                            board[i][j+3] == player && 
                            board[i][j+4] == player) {
                            return true;
                        }
                    }
                    
                    // Check vertical
                    if (i <= BOARD_SIZE - 5) {
                        if (board[i+1][j] == player && 
                            board[i+2][j] == player && 
                            board[i+3][j] == player && 
                            board[i+4][j] == player) {
                            return true;
                        }
                    }
                    
                    // Check diagonal (top-left to bottom-right)
                    if (i <= BOARD_SIZE - 5 && j <= BOARD_SIZE - 5) {
                        if (board[i+1][j+1] == player && 
                            board[i+2][j+2] == player && 
                            board[i+3][j+3] == player && 
                            board[i+4][j+4] == player) {
                            return true;
                        }
                    }
                    
                    // Check diagonal (top-right to bottom-left)
                    if (i <= BOARD_SIZE - 5 && j >= 4) {
                        if (board[i+1][j-1] == player && 
                            board[i+2][j-2] == player && 
                            board[i+3][j-3] == player && 
                            board[i+4][j-4] == player) {
                            return true;
                        }
                    }
                }
            }
        }
        
        return false;
    }
    
    /**
     * Updates the board with a player's move.
     * This method should be called after validating the move.
     *
     * @param row The row coordinate of the move.
     * @param col The column coordinate of the move.
     * @param playerId The ID of the player making the move (1 or 2).
     */
    public void makeMove(int row, int col, int playerId) {
        if (isValidMove(row, col)) {
            board[row][col] = playerId;
        }
    }
    
    /**
     * Gets the current state of the board at a specific position.
     *
     * @param row The row coordinate.
     * @param col The column coordinate.
     * @return The player ID at that position (0 if empty), or -1 if invalid coordinates.
     */
    public int getBoardState(int row, int col) {
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return -1; // Invalid coordinates
        }
        return board[row][col];
    }
}