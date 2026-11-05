/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with 0 (empty positions)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = 0;
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * 
     * @param row The row coordinate where the move is attempted
     * @param col The column coordinate where the move is attempted
     * @return True if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param playerId The identifier of the player to check for win condition
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @return True if the player has won, false otherwise
     */
    public boolean checkWinCondition(int playerId, int row, int col) {
        // Place the move on the board temporarily for checking
        board[row][col] = playerId;
        
        boolean win = checkDirection(playerId, row, col, 0, 1) || // Horizontal
                      checkDirection(playerId, row, col, 1, 0) || // Vertical
                      checkDirection(playerId, row, col, 1, 1) || // Diagonal \
                      checkDirection(playerId, row, col, 1, -1);  // Diagonal /
        
        // Restore the board state
        board[row][col] = 0;
        
        return win;
    }
    
    /**
     * Helper method to check for winning pattern in a specific direction.
     * 
     * @param playerId The identifier of the player to check
     * @param row The starting row coordinate
     * @param col The starting column coordinate
     * @param deltaRow The row increment for checking consecutive pieces
     * @param deltaCol The column increment for checking consecutive pieces
     * @return True if a winning pattern is found in this direction, false otherwise
     */
    private boolean checkDirection(int playerId, int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in positive direction
        count += countInDirection(playerId, row, col, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(playerId, row, col, -deltaRow, -deltaCol);
        
        return count >= 5; // Win condition: 5 consecutive pieces
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param playerId The identifier of the player to check
     * @param row The starting row coordinate
     * @param col The starting column coordinate
     * @param deltaRow The row increment for checking consecutive pieces
     * @param deltaCol The column increment for checking consecutive pieces
     * @return Number of consecutive pieces found in this direction
     */
    private int countInDirection(int playerId, int row, int col, int deltaRow, int deltaCol) {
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