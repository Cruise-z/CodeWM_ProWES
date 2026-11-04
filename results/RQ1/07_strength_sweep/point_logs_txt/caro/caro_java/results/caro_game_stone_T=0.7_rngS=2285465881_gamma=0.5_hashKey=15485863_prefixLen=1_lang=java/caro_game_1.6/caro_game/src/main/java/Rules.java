/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** Game board represented as a 2D array. 
     * 0 = empty, 1 = player 1, 2 = player 2 */
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move at the specified coordinates is valid.
     * A move is valid if:
     * 1. Coordinates are within the board boundaries
     * 2. The position is currently empty (contains 0)
     *
     * @param row The row coordinate to validate
     * @param col The column coordinate to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five of their stones in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if a player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(row, col, 0, 1)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (checkLine(row, col, 1, 0)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(row, col, 1, 1)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (checkLine(row, col, 1, -1)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there are 5 consecutive stones of the same player
     * in a given direction starting from a specific position.
     *
     * @param startRow Starting row position
     * @param startCol Starting column position
     * @param deltaRow Row increment for each step
     * @param deltaCol Column increment for each step
     * @return true if 5 consecutive stones are found, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol) {
        int player = board[startRow][startCol];
        
        // If starting position is empty, no win is possible
        if (player == 0) {
            return false;
        }
        
        // Check 5 positions in the given direction
        for (int i = 1; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check bounds
            if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
                return false;
            }
            
            // Check if all positions have the same player
            if (board[row][col] != player) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Updates the game board with a player's move.
     * This method assumes the move has already been validated.
     *
     * @param row The row coordinate where the move is made
     * @param col The column coordinate where the move is made
     * @param playerNumber The player number (1 or 2) making the move
     */
    public void makeMove(int row, int col, int playerNumber) {
        board[row][col] = playerNumber;
    }
}