/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private int[][] board;
    
    /**
     * Constructor initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     * A move is valid if:
     * 1. The position is within the board boundaries
     * 2. The position is empty (contains no stone)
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
        
        // Check if the position is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five stones in a row horizontally, vertically, or diagonally.
     *
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param player The player who made the last move (1 or 2)
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check all four directions: horizontal, vertical, diagonal up, diagonal down
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal down-right
               checkDirection(row, col, player, 1, -1);    // Diagonal down-left
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     *
     * @param row The starting row index
     * @param col The starting column index
     * @param player The player to check for
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @return true if a winning line exists in this direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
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
     * @param row The starting row index
     * @param col The starting column index
     * @param player The player to check for
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @return The number of consecutive stones found in this direction
     */
    private int countInDirection(int row, int col, int player, int deltaRow, int deltaCol) {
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
     * Places a stone on the board for the specified player at the given position.
     *
     * @param row The row index where the stone is placed
     * @param col The column index where the stone is placed
     * @param player The player who places the stone (1 or 2)
     */
    public void placeStone(int row, int col, int player) {
        board[row][col] = player;
    }
}