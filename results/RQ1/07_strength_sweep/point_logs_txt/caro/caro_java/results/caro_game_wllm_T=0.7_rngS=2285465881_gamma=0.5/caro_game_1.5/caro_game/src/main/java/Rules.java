/**
 * Rules class defines the core game rules and win conditions for the Caro game.
 * This class encapsulates all the logical checks required to validate moves and determine win states.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The board represented as a 2D array where each cell can be empty (0), player1 (1), or player2 (2). */
    private final int[][] board;
    
    /** Number of consecutive stones required to win the game. */
    private final int winCondition;
    
    /**
     * Constructor initializes the game rules with a default board size and win condition.
     */
    public Rules() {
        this(DEFAULT_BOARD_SIZE, 5); // Default to 15x15 board with 5 in a row to win
    }
    
    /**
     * Constructor initializes the game rules with specified board size and win condition.
     *
     * @param boardSize The size of the square game board.
     * @param winCondition The number of consecutive stones required to win.
     */
    public Rules(int boardSize, int winCondition) {
        this.board = new int[boardSize][boardSize];
        this.winCondition = winCondition;
    }
    
    /**
     * Validates if a move at the specified position is allowed according to the game rules.
     * A move is valid if the position is within the board boundaries and the cell is empty.
     *
     * @param row The row index of the position to validate.
     * @param col The column index of the position to validate.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the current game state satisfies the win condition.
     * This method determines whether the last placed stone forms a winning sequence.
     *
     * @return true if a player has won, false otherwise.
     */
    public boolean checkWinCondition() {
        // Check all possible directions for a winning sequence
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                // Skip empty cells
                if (board[row][col] == 0) {
                    continue;
                }
                
                // Get the player who placed the stone
                int player = board[row][col];
                
                // Check all 8 directions: horizontal, vertical, and diagonals
                if (checkDirection(row, col, 0, 1, player) ||   // Horizontal right
                    checkDirection(row, col, 1, 0, player) ||   // Vertical down
                    checkDirection(row, col, 1, 1, player) ||   // Diagonal down-right
                    checkDirection(row, col, 1, -1, player)) {  // Diagonal down-left
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if a sequence of stones in a particular direction forms a winning condition.
     *
     * @param startRow Starting row index.
     * @param startCol Starting column index.
     * @param deltaRow Row increment per step in the direction.
     * @param deltaCol Column increment per step in the direction.
     * @param player The player whose stones we're checking for a win.
     * @return true if the player has enough consecutive stones in that direction, false otherwise.
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count starts at 1 because we're checking from the starting position
        
        // Check in the positive direction
        count += countInDirection(startRow, startCol, deltaRow, deltaCol, player);
        
        // Check in the negative direction
        count += countInDirection(startRow, startCol, -deltaRow, -deltaCol, player);
        
        // Return true if we have enough consecutive stones to meet the win condition
        return count >= winCondition;
    }
    
    /**
     * Helper method to count consecutive stones in one direction from a starting point.
     *
     * @param startRow Starting row index.
     * @param startCol Starting column index.
     * @param deltaRow Row increment per step.
     * @param deltaCol Column increment per step.
     * @param player The player whose stones we're counting.
     * @return The number of consecutive stones found in the specified direction.
     */
    private int countInDirection(int startRow, int startCol, int deltaRow, int deltaCol, int player) {
        int count = 0;
        int row = startRow + deltaRow;
        int col = startCol + deltaCol;
        
        // Continue while within bounds and matching player stones
        while (row >= 0 && row < board.length && 
               col >= 0 && col < board[0].length && 
               board[row][col] == player) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Places a stone on the board for the specified player at the given position.
     * This method assumes the move has already been validated.
     *
     * @param row The row index where the stone should be placed.
     * @param col The column index where the stone should be placed.
     * @param player The player ID (1 or 2) placing the stone.
     */
    public void placeStone(int row, int col, int player) {
        board[row][col] = player;
    }
    
    /**
     * Clears the board, resetting all cells to empty.
     */
    public void clearBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                board[i][j] = 0;
            }
        }
    }
    
    /**
     * Gets the current board state.
     *
     * @return A copy of the board state.
     */
    public int[][] getBoard() {
        // Return a deep copy to prevent external modification
        int[][] copy = new int[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            System.arraycopy(board[i], 0, copy[i], 0, board[0].length);
        }
        return copy;
    }
}