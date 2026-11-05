/**
 * Rules class encapsulates the core game rules for Caro.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /** The current player turn (1 for Player 1, 2 for Player 2). */
    private int currentPlayer;
    
    /**
     * Constructs a new Rules instance with a default-sized board.
     */
    public Rules() {
        this.board = new int[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 1;
    }
    
    /**
     * Validates if a move is legal according to Caro game rules.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // In a real implementation, additional rules could be checked here,
        // such as adjacency restrictions or ko rule in some variants
        
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     *
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col) {
        // Get the current player's mark
        int playerMark = currentPlayer;
        
        // Check all possible directions for a winning sequence
        return checkDirection(row, col, 0, 1, playerMark) || // Horizontal
               checkDirection(row, col, 1, 0, playerMark) || // Vertical
               checkDirection(row, col, 1, 1, playerMark) || // Diagonal \
               checkDirection(row, col, 1, -1, playerMark);   // Diagonal /
    }
    
    /**
     * Helper method to check if there are five consecutive stones in a given direction.
     *
     * @param row the starting row index
     * @param col the starting column index
     * @param deltaRow the row step in the direction to check
     * @param deltaCol the column step in the direction to check
     * @param playerMark the player's mark to check for
     * @return true if there are five consecutive marks in the specified direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int playerMark) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, playerMark);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, playerMark);
        
        // Return true if there are at least 5 consecutive stones
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in a particular direction.
     *
     * @param row the starting row index
     * @param col the starting column index
     * @param deltaRow the row step in the direction to check
     * @param deltaCol the column step in the direction to check
     * @param playerMark the player's mark to check for
     * @return the number of consecutive stones found in the specified direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, int playerMark) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        // Continue while we're within the board and the stones match
        while (currentRow >= 0 && currentRow < DEFAULT_BOARD_SIZE && 
               currentCol >= 0 && currentCol < DEFAULT_BOARD_SIZE && 
               board[currentRow][currentCol] == playerMark) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Records a move on the board for the current player.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     */
    public void recordMove(int row, int col) {
        board[row][col] = currentPlayer;
    }
    
    /**
     * Switches the current player turn.
     */
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
    }
    
    /**
     * Gets the current player turn.
     *
     * @return the current player (1 or 2)
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }
}