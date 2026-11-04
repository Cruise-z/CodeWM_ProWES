/**
 * Rules class implements the core game rules for the Caro game.
 * This class validates moves and checks win conditions.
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
     * Validates if a move is valid according to the game rules.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is currently empty (contains 0)
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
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
     * Checks if a player has won the game based on the current board state.
     * A player wins by getting five consecutive stones in a row, column, or diagonal.
     *
     * @return true if a win condition is met, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns on the board
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                // Skip empty positions
                if (board[row][col] == 0) {
                    continue;
                }
                
                int player = board[row][col];
                
                // Check horizontal pattern
                if (col <= BOARD_SIZE - 5) {
                    if (board[row][col+1] == player && 
                        board[row][col+2] == player && 
                        board[row][col+3] == player && 
                        board[row][col+4] == player) {
                        return true;
                    }
                }
                
                // Check vertical pattern
                if (row <= BOARD_SIZE - 5) {
                    if (board[row+1][col] == player && 
                        board[row+2][col] == player && 
                        board[row+3][col] == player && 
                        board[row+4][col] == player) {
                        return true;
                    }
                }
                
                // Check diagonal pattern (top-left to bottom-right)
                if (row <= BOARD_SIZE - 5 && col <= BOARD_SIZE - 5) {
                    if (board[row+1][col+1] == player && 
                        board[row+2][col+2] == player && 
                        board[row+3][col+3] == player && 
                        board[row+4][col+4] == player) {
                        return true;
                    }
                }
                
                // Check diagonal pattern (top-right to bottom-left)
                if (row <= BOARD_SIZE - 5 && col >= 4) {
                    if (board[row+1][col-1] == player && 
                        board[row+2][col-2] == player && 
                        board[row+3][col-3] == player && 
                        board[row+4][col-4] == player) {
                        return true;
                    }
                }
            }
        }
        
        return false;
    }
    
    /**
     * Places a stone on the board at the specified position for the given player.
     * This method assumes the move has already been validated.
     *
     * @param row The row coordinate where the stone is placed
     * @param col The column coordinate where the stone is placed
     * @param player The player ID (1 or 2) placing the stone
     */
    public void placeStone(int row, int col, int player) {
        board[row][col] = player;
    }
    
    /**
     * Gets the current state of a specific position on the board.
     *
     * @param row The row coordinate of the position
     * @param col The column coordinate of the position
     * @return The player ID occupying the position (0 if empty)
     */
    public int getPositionState(int row, int col) {
        return board[row][col];
    }
}