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
                board[i][j] = 0;
            }
        }
    }
    
    /**
     * Validates if a move at the given coordinates is valid.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is empty (contains 0)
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
     * Checks if the current player has won the game.
     * A player wins by getting five of their marks in a row horizontally,
     * vertically, or diagonally.
     * 
     * @return true if a player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns on the board
        // For simplicity, we'll just check a few key patterns
        // In a full implementation, this would check all directions
        
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row][col+1] &&
                    board[row][col] == board[row][col+2] &&
                    board[row][col] == board[row][col+3] &&
                    board[row][col] == board[row][col+4]) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row <= BOARD_SIZE - 5; row++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row+1][col] &&
                    board[row][col] == board[row+2][col] &&
                    board[row][col] == board[row+3][col] &&
                    board[row][col] == board[row+4][col]) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row+1][col+1] &&
                    board[row][col] == board[row+2][col+2] &&
                    board[row][col] == board[row+3][col+3] &&
                    board[row][col] == board[row+4][col+4]) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row+1][col-1] &&
                    board[row][col] == board[row+2][col-2] &&
                    board[row][col] == board[row+3][col-3] &&
                    board[row][col] == board[row+4][col-4]) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Places a player's mark on the board at the specified coordinates.
     * This method assumes the move is valid (should be validated before calling).
     * 
     * @param row The row coordinate where the mark is placed
     * @param col The column coordinate where the mark is placed
     * @param playerId The ID of the player making the move (1 or 2)
     */
    public void makeMove(int row, int col, int playerId) {
        if (isValidMove(row, col)) {
            board[row][col] = playerId;
        }
    }
    
    /**
     * Gets the current state of the board at the specified coordinates.
     * 
     * @param row The row coordinate
     * @param col The column coordinate
     * @return The player ID at that position (0 if empty), or -1 if invalid coordinates
     */
    public int getBoardState(int row, int col) {
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return -1; // Invalid coordinates
        }
        return board[row][col];
    }
}