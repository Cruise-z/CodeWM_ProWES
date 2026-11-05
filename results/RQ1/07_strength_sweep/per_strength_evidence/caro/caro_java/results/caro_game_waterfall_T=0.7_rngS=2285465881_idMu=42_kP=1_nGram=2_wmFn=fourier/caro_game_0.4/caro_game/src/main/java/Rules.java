/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within the board boundaries
     * and the cell is empty (contains 0).
     *
     * @param row The row index of the position to validate
     * @param col The column index of the position to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five consecutive stones in a row,
     * column, or diagonal.
     *
     * @param player The player ID (1 or 2) to check for win condition
     * @param row The row index of the last move made
     * @param col The column index of the last move made
     * @return true if the specified player has won, false otherwise
     */
    public boolean checkWinCondition(int player, int row, int col) {
        // Check all four directions: horizontal, vertical, diagonal down-right, diagonal up-right
        return checkDirection(player, row, col, 0, 1) ||   // Horizontal
               checkDirection(player, row, col, 1, 0) ||   // Vertical
               checkDirection(player, row, col, 1, 1) ||   // Diagonal down-right
               checkDirection(player, row, col, 1, -1);    // Diagonal up-right
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param player The player ID to check for
     * @param row Starting row index
     * @param col Starting column index
     * @param deltaRow Row increment for direction
     * @param deltaCol Column increment for direction
     * @return true if a winning sequence exists in this direction, false otherwise
     */
    private boolean checkDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move itself
        
        // Check in positive direction
        count += countInDirection(player, row, col, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(player, row, col, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param player The player ID to check for
     * @param row Starting row index
     * @param col Starting column index
     * @param deltaRow Row increment for direction
     * @param deltaCol Column increment for direction
     * @return number of consecutive stones in this direction
     */
    private int countInDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == player) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Records a move on the game board.
     *
     * @param player The player ID (1 or 2) making the move
     * @param row The row index of the move
     * @param col The column index of the move
     */
    public void recordMove(int player, int row, int col) {
        board[row][col] = player;
    }
}