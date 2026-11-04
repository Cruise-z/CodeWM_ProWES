/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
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
     * Validates if a move is valid according to the game rules.
     * A move is valid if:
     * - The position is within the board boundaries
     * - The position is empty (contains 0)
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five of their pieces in a row horizontally,
     * vertically, or diagonally.
     *
     * @param playerId The ID of the player to check for a win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int playerId) {
        // Check all possible winning patterns on the board
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] == playerId) {
                    // Check horizontal
                    if (checkDirection(row, col, 0, 1, playerId)) {
                        return true;
                    }
                    // Check vertical
                    if (checkDirection(row, col, 1, 0, playerId)) {
                        return true;
                    }
                    // Check diagonal (top-left to bottom-right)
                    if (checkDirection(row, col, 1, 1, playerId)) {
                        return true;
                    }
                    // Check diagonal (bottom-left to top-right)
                    if (checkDirection(row, col, 1, -1, playerId)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for a winning sequence in a given direction.
     *
     * @param startRow Starting row index
     * @param startCol Starting column index
     * @param deltaRow Row increment for the direction
     * @param deltaCol Column increment for the direction
     * @param playerId The ID of the player to check for a win condition
     * @return true if a winning sequence exists in this direction, false otherwise
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, int playerId) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        // Count consecutive pieces in the specified direction
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && 
               board[row][col] == playerId) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        return count >= 5;
    }
    
    /**
     * Updates the game board with a player's move.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param playerId The ID of the player making the move
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int row, int col, int playerId) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = playerId;
        return true;
    }
}