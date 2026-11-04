/**
 * Rules class implements the core game rules for the Caro game.
 * This class validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with 0 (empty cells)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = 0;
            }
        }
    }
    
    /**
     * Validates if a move is allowed according to the game rules.
     * 
     * @param row The row position to validate
     * @param col The column position to validate
     * @param playerId The ID of the player making the move
     * @return True if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, int playerId) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // In Caro game, any empty cell is valid to place a mark
        // Additional rules could be added here if needed
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The row position of the last move
     * @param col The column position of the last move
     * @param playerId The ID of the player to check for win condition
     * @return True if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerId) {
        // Check for win in all four directions: horizontal, vertical, diagonal
        return checkDirection(row, col, playerId, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerId, 1, 0) ||   // Vertical
               checkDirection(row, col, playerId, 1, 1) ||   // Diagonal \
               checkDirection(row, col, playerId, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param playerId The player ID to check
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return True if a winning line is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in positive direction
        count += countInDirection(row, col, playerId, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, playerId, -deltaRow, -deltaCol);
        
        // Win condition: 5 consecutive pieces
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param playerId The player ID to count
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return Number of consecutive pieces in the given direction
     */
    private int countInDirection(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == playerId) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Updates the board with a player's move.
     * 
     * @param row The row position to update
     * @param col The column position to update
     * @param playerId The ID of the player making the move
     */
    public void updateBoard(int row, int col, int playerId) {
        board[row][col] = playerId;
    }
    
    /**
     * Checks if the board is full (no more moves possible).
     * 
     * @return True if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}