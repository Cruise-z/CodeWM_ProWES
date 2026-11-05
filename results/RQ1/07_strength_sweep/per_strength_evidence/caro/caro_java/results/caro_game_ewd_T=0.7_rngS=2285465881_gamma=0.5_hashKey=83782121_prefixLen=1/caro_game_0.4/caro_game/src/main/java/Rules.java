/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Constructs a new Rules instance and initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     *
     * @param row The row index where the move is attempted.
     * @param col The column index where the move is attempted.
     * @param player The player making the move (1 or 2).
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col, int player) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // Check if the player is valid (1 or 2)
        if (player != 1 && player != 2) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player to check for win condition.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check all four directions: horizontal, vertical, diagonal (top-left to bottom-right),
        // and diagonal (top-right to bottom-left)
        return checkDirection(row, col, player, 0, 1) || // Horizontal
               checkDirection(row, col, player, 1, 0) || // Vertical
               checkDirection(row, col, player, 1, 1) || // Diagonal \
               checkDirection(row, col, player, 1, -1);  // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row The starting row index.
     * @param col The starting column index.
     * @param player The player to check.
     * @param deltaRow The row increment for each step in the direction.
     * @param deltaCol The column increment for each step in the direction.
     * @return true if a winning sequence is found, false otherwise.
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current stone
        
        // Check in the positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        // If there are 5 or more stones in a line, the player wins
        return count >= 5;
    }
    
    /**
     * Helper method to count stones in a specific direction from a given position.
     *
     * @param row The starting row index.
     * @param col The starting column index.
     * @param player The player to check.
     * @param deltaRow The row increment for each step.
     * @param deltaCol The column increment for each step.
     * @return The number of consecutive stones in the specified direction.
     */
    private int countInDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE) {
            
            if (board[currentRow][currentCol] == player) {
                count++;
                currentRow += deltaRow;
                currentCol += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
    
    /**
     * Places a stone on the board for the specified player at the given position.
     *
     * @param row The row index where the stone is placed.
     * @param col The column index where the stone is placed.
     * @param player The player placing the stone (1 or 2).
     */
    public void placeStone(int row, int col, int player) {
        if (isValidMove(row, col, player)) {
            board[row][col] = player;
        }
    }
}