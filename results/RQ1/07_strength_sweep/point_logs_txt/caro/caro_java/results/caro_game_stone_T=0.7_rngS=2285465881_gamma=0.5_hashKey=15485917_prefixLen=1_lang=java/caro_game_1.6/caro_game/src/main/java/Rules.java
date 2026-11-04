/**
 * Rules class implements the core game rules for the Caro game.
 * This class validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board size. Default is 19x19. */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Default constructor initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * A move is valid if:
     * 1. The position is within the board boundaries
     * 2. The position is empty (contains no stone)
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
        
        // Check if position is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five stones in a row horizontally, vertically, or diagonally.
     *
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerId The ID of the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerId) {
        // Validate input parameters
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Place the stone temporarily to check win condition
        board[row][col] = playerId;
        
        boolean win = checkDirection(row, col, playerId, 0, 1) ||  // Horizontal
                      checkDirection(row, col, playerId, 1, 0) ||  // Vertical
                      checkDirection(row, col, playerId, 1, 1) ||  // Diagonal \
                      checkDirection(row, col, playerId, 1, -1);   // Diagonal /
        
        // Remove the temporary stone
        board[row][col] = 0;
        
        return win;
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     *
     * @param row Starting row index
     * @param col Starting column index
     * @param playerId The ID of the player to check for
     * @param deltaRow Row increment for the direction
     * @param deltaCol Column increment for the direction
     * @return true if a winning line is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 1; // Count the stone at the starting position
        
        // Check in positive direction
        count += countInDirection(row, col, playerId, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, playerId, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param row Starting row index
     * @param col Starting column index
     * @param playerId The ID of the player to check for
     * @param deltaRow Row increment for the direction
     * @param deltaCol Column increment for the direction
     * @return Number of consecutive stones in the specified direction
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