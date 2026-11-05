/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (n x n). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with 0s (empty positions)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = 0;
            }
        }
    }
    
    /**
     * Validates if a move at the specified position is valid.
     * 
     * @param row The row position to validate
     * @param col The column position to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the specified player has won the game after making a move.
     * 
     * @param row The row position where the last move was made
     * @param col The column position where the last move was made
     * @param playerId The ID of the player who made the move (1 or 2)
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerId) {
        // Place the move on the board temporarily for checking
        board[row][col] = playerId;
        
        boolean win = checkDirection(row, col, playerId, 0, 1) || // Horizontal
                      checkDirection(row, col, playerId, 1, 0) || // Vertical
                      checkDirection(row, col, playerId, 1, 1) || // Diagonal /
                      checkDirection(row, col, playerId, 1, -1);  // Diagonal \
        
        // Reset the board position
        board[row][col] = 0;
        
        return win;
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param playerId The player ID to check for
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check positive direction
        count += countInDirection(row, col, playerId, deltaRow, deltaCol);
        
        // Check negative direction
        count += countInDirection(row, col, playerId, -deltaRow, -deltaCol);
        
        return count >= 5; // Win condition: 5 in a row
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param playerId The player ID to count
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return Number of consecutive pieces in the specified direction
     */
    private int countInDirection(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
            if (board[r][c] == playerId) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
}