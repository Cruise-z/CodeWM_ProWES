/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board size - default is 15x15 */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array */
    private final int[][] board;
    
    /** The winning length required to win */
    private static final int WIN_LENGTH = 5;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * A move is valid if:
     * 1. The position is within the board boundaries
     * 2. The position is empty (no stone already placed)
     *
     * @param row the row position to validate
     * @param col the column position to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if a player has won the game after making a move.
     * A player wins by getting 5 stones in a row horizontally, vertically, or diagonally.
     *
     * @param row the row position where the last stone was placed
     * @param col the column position where the last stone was placed
     * @param player the player who made the move (1 for Player 1, 2 for Player 2)
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Place the stone temporarily for checking
        board[row][col] = player;
        
        // Check all four directions: horizontal, vertical, diagonal up, diagonal down
        boolean win = checkDirection(row, col, 0, 1, player) || // Horizontal
                      checkDirection(row, col, 1, 0, player) || // Vertical
                      checkDirection(row, col, 1, 1, player) || // Diagonal down-right
                      checkDirection(row, col, 1, -1, player);  // Diagonal down-left
        
        // Reset the board position
        board[row][col] = 0;
        
        return win;
    }
    
    /**
     * Helper method to check if there are enough consecutive stones in a particular direction.
     *
     * @param row the starting row position
     * @param col the starting column position
     * @param deltaRow the row increment for direction checking
     * @param deltaCol the column increment for direction checking
     * @param player the player to check for
     * @return true if there are enough consecutive stones to form a win, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countConsecutive(row, col, deltaRow, deltaCol, player);
        
        // Check in negative direction
        count += countConsecutive(row, col, -deltaRow, -deltaCol, player);
        
        return count >= WIN_LENGTH;
    }
    
    /**
     * Helper method to count consecutive stones in a given direction.
     *
     * @param row the starting row position
     * @param col the starting column position
     * @param deltaRow the row increment for direction checking
     * @param deltaCol the column increment for direction checking
     * @param player the player to check for
     * @return the number of consecutive stones found in that direction
     */
    private int countConsecutive(int row, int col, int deltaRow, int deltaCol, int player) {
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