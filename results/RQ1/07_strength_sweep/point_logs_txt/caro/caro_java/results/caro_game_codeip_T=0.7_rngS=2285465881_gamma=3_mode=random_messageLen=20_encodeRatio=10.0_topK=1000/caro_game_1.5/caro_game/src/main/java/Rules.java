/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 19;
    private final int[][] board;
    
    /** 
     * Constructor initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move at the given position is valid.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row The row index of the move
     * @param col The column index of the move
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
     * Checks if the current player has won the game.
     * A player wins by getting five of their stones in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if there's a win condition, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible win conditions on the board
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] != 0) {
                    int player = board[row][col];
                    if (checkWinAtPosition(row, col, player)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check if a player has won starting from a specific position.
     *
     * @param row The row index of the starting position
     * @param col The column index of the starting position
     * @param player The player to check for win condition
     * @return true if the player has won from this position, false otherwise
     */
    private boolean checkWinAtPosition(int row, int col, int player) {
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
        return false;
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     *
     * @param startRow The starting row index
     * @param startCol The starting column index
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @param player The player to check
     * @return true if a line of 5 consecutive stones of the same player exists in this direction
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, int player) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        // Count stones in the positive direction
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
        
        // A win occurs when there are 5 or more consecutive stones
        return count >= 5;
    }
    
    /**
     * Places a stone on the board for the specified player at the given position.
     * This method assumes the move has already been validated.
     *
     * @param row The row index where the stone is placed
     * @param col The column index where the stone is placed
     * @param player The player placing the stone (1 or 2)
     */
    public void placeStone(int row, int col, int player) {
        board[row][col] = player;
    }
}