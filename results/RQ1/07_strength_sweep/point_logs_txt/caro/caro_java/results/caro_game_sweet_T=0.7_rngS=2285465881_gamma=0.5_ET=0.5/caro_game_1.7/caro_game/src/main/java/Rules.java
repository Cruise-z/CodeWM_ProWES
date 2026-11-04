/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board size - default is 19x19 */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array */
    private int[][] board;
    
    /**
     * Constructor initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * A move is valid if it's within the board boundaries and the position is empty.
     *
     * @param move an array representing the move coordinates [row, column]
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int[] move) {
        // Check if move is null
        if (move == null) {
            return false;
        }
        
        // Check if move has correct number of elements
        if (move.length != 2) {
            return false;
        }
        
        int row = move[0];
        int col = move[1];
        
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the current move results in a win condition.
     * A win occurs when a player has 5 consecutive stones in a row, column, or diagonal.
     *
     * @param move an array representing the move coordinates [row, column]
     * @return true if the move results in a win, false otherwise
     */
    public boolean checkWinCondition(int[] move) {
        // Check if move is null
        if (move == null) {
            return false;
        }
        
        // Check if move has correct number of elements
        if (move.length != 2) {
            return false;
        }
        
        int row = move[0];
        int col = move[1];
        
        // Get the player who made the move (1 for player1, 2 for player2)
        int player = board[row][col];
        
        // If no player has placed a stone at this position, return false
        if (player == 0) {
            return false;
        }
        
        // Check all four directions: horizontal, vertical, diagonal down-right, diagonal down-left
        return checkDirection(row, col, 0, 1, player) ||   // Horizontal
               checkDirection(row, col, 1, 0, player) ||   // Vertical
               checkDirection(row, col, 1, 1, player) ||   // Diagonal down-right
               checkDirection(row, col, 1, -1, player);    // Diagonal down-left
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row starting row position
     * @param col starting column position
     * @param deltaRow row increment for direction checking
     * @param deltaCol column increment for direction checking
     * @param player the player ID to check for
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, player);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, player);
        
        // If we have 5 or more stones in a line, we have a win
        return count >= 5;
    }
    
    /**
     * Helper method to count stones in a particular direction.
     *
     * @param row starting row position
     * @param col starting column position
     * @param deltaRow row increment for direction checking
     * @param deltaCol column increment for direction checking
     * @param player the player ID to check for
     * @return number of consecutive stones in the specified direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        // Continue counting while we're within bounds and find matching stones
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE && board[r][c] == player) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }
        
        return count;
    }
}