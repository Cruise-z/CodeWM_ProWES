/**
 * Rules class implements the core game rules for the Caro game.
 * This class validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (n x n). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row the row index of the position to validate
     * @param col the column index of the position to validate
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
     * Checks if the specified player has won the game.
     * A player wins by getting five of their stones in a row horizontally,
     * vertically, or diagonally.
     *
     * @param player the player ID (1 or 2) to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player) {
        // Check all possible winning patterns on the board
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] == player) {
                    // Check horizontal win
                    if (checkDirection(row, col, 0, 1, player)) {
                        return true;
                    }
                    // Check vertical win
                    if (checkDirection(row, col, 1, 0, player)) {
                        return true;
                    }
                    // Check diagonal win (top-left to bottom-right)
                    if (checkDirection(row, col, 1, 1, player)) {
                        return true;
                    }
                    // Check anti-diagonal win (top-right to bottom-left)
                    if (checkDirection(row, col, 1, -1, player)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param startRow the starting row index
     * @param startCol the starting column index
     * @param deltaRow the row increment for checking consecutive positions
     * @param deltaCol the column increment for checking consecutive positions
     * @param player the player ID to check for
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, int player) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        // Count consecutive stones in the given direction
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && 
               board[row][col] == player) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        // Return true if we found at least 5 consecutive stones
        return count >= 5;
    }
    
    /**
     * Places a stone for the specified player at the given position.
     * This method assumes the move is valid and updates the board state.
     *
     * @param row the row index where the stone should be placed
     * @param col the column index where the stone should be placed
     * @param player the player ID (1 or 2) placing the stone
     */
    public void placeStone(int row, int col, int player) {
        board[row][col] = player;
    }
}