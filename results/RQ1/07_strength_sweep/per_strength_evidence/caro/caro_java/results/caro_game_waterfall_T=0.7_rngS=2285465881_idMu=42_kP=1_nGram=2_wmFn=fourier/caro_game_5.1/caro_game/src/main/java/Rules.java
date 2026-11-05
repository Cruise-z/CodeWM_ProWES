/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles validation of moves and checking for win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array of integers. */
    private static final int BOARD_SIZE = 15;
    private int[][] board;
    
    /** 
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is legal according to Caro game rules.
     * 
     * @param row the row position of the move
     * @param col the column position of the move
     * @param player the player making the move (1 or 2)
     * @return true if the move is valid, false otherwise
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
        
        // In Caro game, any empty position is valid to place a stone
        // Additional validation could be added here if needed
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row the last move row position
     * @param col the last move column position
     * @param player the player to check for victory
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check all possible directions for a winning sequence:
        // horizontal, vertical, diagonal (top-left to bottom-right),
        // and diagonal (top-right to bottom-left)
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal \
               checkDirection(row, col, player, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check if there are five consecutive stones in a given direction.
     * 
     * @param row the starting row position
     * @param col the starting column position
     * @param player the player to check for
     * @param deltaRow the row increment for direction checking
     * @param deltaCol the column increment for direction checking
     * @return true if there are five consecutive stones in that direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current stone
        
        // Check in the positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        // If there are at least 5 stones in a line, the player wins
        return count >= 5;
    }
    
    /**
     * Counts consecutive stones in a particular direction from a starting position.
     * 
     * @param row the starting row position
     * @param col the starting column position
     * @param player the player to check for
     * @param deltaRow the row increment for direction checking
     * @param deltaCol the column increment for direction checking
     * @return number of consecutive stones found in that direction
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
     * Updates the game board with a player's move.
     * 
     * @param row the row position where the move is made
     * @param col the column position where the move is made
     * @param player the player making the move (1 or 2)
     */
    public void updateBoard(int row, int col, int player) {
        board[row][col] = player;
    }
}