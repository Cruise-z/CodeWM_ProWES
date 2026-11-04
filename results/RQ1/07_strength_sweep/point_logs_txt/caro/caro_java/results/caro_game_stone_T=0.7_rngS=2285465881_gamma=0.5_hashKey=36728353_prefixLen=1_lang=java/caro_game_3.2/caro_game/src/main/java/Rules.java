/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 15x15). */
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
     * Validates if a move is valid according to Caro game rules.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is empty (contains no stone)
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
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
     * Checks if a player has won the game after making a move.
     * A player wins by getting five consecutive stones in a row,
     * column, or diagonal.
     *
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param player The player who made the last move (1 or 2)
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal \
               checkDirection(row, col, player, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row The starting row coordinate
     * @param col The starting column coordinate
     * @param player The player to check for
     * @param deltaRow The row increment for the direction
     * @param deltaCol The column increment for the direction
     * @return true if a winning sequence exists in this direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count stones in one direction from a given position.
     *
     * @param row The starting row coordinate
     * @param col The starting column coordinate
     * @param player The player to check for
     * @param deltaRow The row increment for the direction
     * @param deltaCol The column increment for the direction
     * @return The number of consecutive stones of the player in this direction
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
     * Assumes the move is already validated.
     *
     * @param row The row coordinate to place the stone
     * @param col The column coordinate to place the stone
     * @param player The player placing the stone (1 or 2)
     */
    public void placeStone(int row, int col, int player) {
        board[row][col] = player;
    }
}