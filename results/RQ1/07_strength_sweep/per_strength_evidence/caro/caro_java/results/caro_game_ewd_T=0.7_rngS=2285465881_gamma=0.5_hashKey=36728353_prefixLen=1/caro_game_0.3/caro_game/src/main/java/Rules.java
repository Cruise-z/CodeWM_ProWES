/**
 * Rules class defines the core rules of the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The size of the game board (15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final String[][] board;
    
    /**
     * Constructor initializes the game board.
     */
    public Rules() {
        this.board = new String[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty cells
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = "";
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     *
     * @param row The row index where the move is attempted.
     * @param col The column index where the move is attempted.
     * @param player The player making the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col, String player) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (!board[row][col].isEmpty()) {
            return false;
        }
        
        // Additional rule checks can be added here
        // For now, we only check boundaries and occupancy
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the last move.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, String player) {
        // Check horizontal, vertical, and diagonal lines for five consecutive stones
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal /
               checkDirection(row, col, player, 1, -1);    // Diagonal \
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     * 
     * @param row The starting row index.
     * @param col The starting column index.
     * @param player The player to check for.
     * @param deltaRow The row increment for the direction.
     * @param deltaCol The column increment for the direction.
     * @return true if a winning line is found, false otherwise.
     */
    private boolean checkDirection(int row, int col, String player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current stone
        
        // Check in the positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     * 
     * @param row The starting row index.
     * @param col The starting column index.
     * @param player The player to check for.
     * @param deltaRow The row increment for the direction.
     * @param deltaCol The column increment for the direction.
     * @return The number of consecutive stones in the specified direction.
     */
    private int countInDirection(int row, int col, String player, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
            if (board[r][c].equals(player)) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
    
    /**
     * Records a move on the board.
     * 
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @param player The player making the move.
     */
    public void recordMove(int row, int col, String player) {
        board[row][col] = player;
    }
}