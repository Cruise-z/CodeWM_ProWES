/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board size - default is 19x19 */
    private static final int BOARD_SIZE = 19;
    
    /** The winning line length - default is 5 in a row */
    private static final int WINNING_LINE_LENGTH = 5;
    
    /** The game board represented as a 2D array */
    private final int[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move at the given position is valid.
     * A move is valid if the position is within board boundaries and the cell is empty.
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
        
        // Check if cell is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting WINNING_LINE_LENGTH pieces in a row horizontally,
     * vertically, or diagonally.
     *
     * @param player The player ID (1 or 2)
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player, int row, int col) {
        if (player != 1 && player != 2) {
            return false;
        }
        
        // Mark the position as occupied by the current player
        board[row][col] = player;
        
        // Check all four directions: horizontal, vertical, diagonal (top-left to bottom-right),
        // and diagonal (bottom-left to top-right)
        return checkDirection(player, row, col, 0, 1) ||   // Horizontal
               checkDirection(player, row, col, 1, 0) ||   // Vertical
               checkDirection(player, row, col, 1, 1) ||   // Diagonal \
               checkDirection(player, row, col, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     *
     * @param player The player ID (1 or 2)
     * @param row The starting row index
     * @param col The starting column index
     * @param deltaRow The row increment for each step in the direction
     * @param deltaCol The column increment for each step in the direction
     * @return true if a winning line is found, false otherwise
     */
    private boolean checkDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move
        
        // Check in positive direction
        count += countInDirection(player, row, col, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(player, row, col, -deltaRow, -deltaCol);
        
        return count >= WINNING_LINE_LENGTH;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     *
     * @param player The player ID (1 or 2)
     * @param row The starting row index
     * @param col The starting column index
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @return The number of consecutive pieces found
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
}