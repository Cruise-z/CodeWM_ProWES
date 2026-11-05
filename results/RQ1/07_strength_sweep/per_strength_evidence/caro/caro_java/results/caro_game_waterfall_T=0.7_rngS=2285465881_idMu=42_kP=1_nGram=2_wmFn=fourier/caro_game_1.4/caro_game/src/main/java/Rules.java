/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** 2D array representing the game board. */
    private final int[][] board;
    
    /** Current player turn (1 or 2). */
    private int currentPlayer;
    
    /**
     * Constructor initializes the game board and sets the current player.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        this.currentPlayer = 1;
    }
    
    /**
     * Validates if a move at the specified position is valid.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is empty (contains 0)
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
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
     * A player wins by getting 5 consecutive stones in a row, column, or diagonal.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] != 0) {
                    int player = board[row][col];
                    
                    // Check horizontal
                    if (checkDirection(row, col, 0, 1, player)) {
                        return true;
                    }
                    
                    // Check vertical
                    if (checkDirection(row, col, 1, 0, player)) {
                        return true;
                    }
                    
                    // Check diagonal (top-left to bottom-right)
                    if (checkDirection(row, col, 1, 1, player)) {
                        return true;
                    }
                    
                    // Check diagonal (top-right to bottom-left)
                    if (checkDirection(row, col, 1, -1, player)) {
                        return true;
                    }
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there are 5 consecutive stones in a given direction.
     *
     * @param startRow starting row position
     * @param startCol starting column position
     * @param deltaRow row increment for direction
     * @param deltaCol column increment for direction
     * @param player the player to check for
     * @return true if 5 consecutive stones are found, false otherwise
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, int player) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        // Count in the positive direction
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && 
               board[row][col] == player) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        // Reset to starting position and count in the negative direction
        row = startRow - deltaRow;
        col = startCol - deltaCol;
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && 
               board[row][col] == player) {
            count++;
            row -= deltaRow;
            col -= deltaCol;
        }
        
        // If we found 5 or more consecutive stones, player wins
        return count >= 5;
    }
    
    /**
     * Places a stone on the board for the current player.
     * Assumes the move is already validated.
     *
     * @param row the row coordinate where to place the stone
     * @param col the column coordinate where to place the stone
     */
    public void placeStone(int row, int col) {
        board[row][col] = currentPlayer;
        // Switch player turn
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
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