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
        // Initialize board with 0s (empty positions)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = 0;
            }
        }
    }

    /**
     * Validates if a move at the specified position is valid.
     * A move is valid if:
     * 1. The position is within the board boundaries
     * 2. The position is empty (contains 0)
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if position is empty
        return board[row][col] == 0;
    }

    /**
     * Checks if a player has won the game.
     * A player wins by getting five of their marks in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if a player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkDirection(row, col, 0, 1)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (checkDirection(row, col, 1, 0)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkDirection(row, col, 1, 1)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (checkDirection(row, col, 1, -1)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there are 5 consecutive marks in a given direction.
     *
     * @param startRow Starting row index
     * @param startCol Starting column index
     * @param deltaRow Row increment for each step
     * @param deltaCol Column increment for each step
     * @return true if 5 consecutive marks are found, false otherwise
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol) {
        // Get the mark of the first position
        int firstMark = board[startRow][startCol];
        
        // If first position is empty, no win is possible
        if (firstMark == 0) {
            return false;
        }
        
        // Check 4 more positions in the specified direction
        for (int i = 1; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // If position is out of bounds or doesn't match first mark, no win
            if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE ||
                board[row][col] != firstMark) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     * This method assumes the move is already validated.
     *
     * @param row The row index where the mark is placed
     * @param col The column index where the mark is placed
     * @param player The player ID (1 or 2) whose mark is placed
     */
    public void placeMark(int row, int col, int player) {
        board[row][col] = player;
    }
}