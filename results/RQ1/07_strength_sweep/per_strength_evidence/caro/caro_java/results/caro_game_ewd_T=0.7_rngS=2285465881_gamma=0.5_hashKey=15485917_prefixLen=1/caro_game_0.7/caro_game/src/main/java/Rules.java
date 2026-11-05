/**
 * Rules class implements the core game rules for the Caro game.
 * This class validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** 2D array representing the game board. */
    private final int[][] board;
    
    /**
     * Default constructor initializes the game board.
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
     * Checks if a move is valid without parameters.
     * This is a simplified version for demonstration purposes.
     * In a real implementation, this would require position information.
     *
     * @return true for demonstration purposes
     */
    public boolean isValidMove() {
        // For simplicity in this demo, always return true
        // In a real implementation, this would validate based on game state
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * This method checks all possible winning conditions:
     * horizontal, vertical, and both diagonal lines.
     *
     * @param player The player ID (1 or 2) to check for win condition
     * @return true if the specified player has won, false otherwise
     */
    public boolean checkWinCondition(int player) {
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(player, row, col, 0, 1)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (checkLine(player, row, col, 1, 0)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(player, row, col, 1, 1)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (bottom-left to top-right)
        for (int row = 4; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(player, row, col, -1, 1)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Checks if a line of five consecutive cells belongs to the specified player.
     *
     * @param player The player ID (1 or 2) to check
     * @param startRow The starting row index of the line
     * @param startCol The starting column index of the line
     * @param deltaRow The row increment for moving along the line
     * @param deltaCol The column increment for moving along the line
     * @return true if the line consists of five consecutive cells belonging to the player
     */
    private boolean checkLine(int player, int startRow, int startCol, int deltaRow, int deltaCol) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check if the current cell belongs to the specified player
            if (board[row][col] != player) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Checks win condition without parameters.
     * This is a simplified version for demonstration purposes.
     * In a real implementation, this would require player information.
     *
     * @return false for demonstration purposes
     */
    public boolean checkWinCondition() {
        // For simplicity in this demo, always return false
        // In a real implementation, this would check the current game state
        return false;
    }
    
    /**
     * Places a move on the board for the specified player at the given position.
     *
     * @param player The player ID (1 or 2) making the move
     * @param row The row index where the move is placed
     * @param col The column index where the move is placed
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int player, int row, int col) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
            return true;
        }
        return false;
    }
}