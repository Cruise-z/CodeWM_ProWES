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
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param player The player making the move (1 or 2)
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, int player) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // In Caro game, any empty cell is a valid move
        // Additional rules can be added here if needed
        return true;
    }
    
    /**
     * Checks if a player has won the game.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param player The player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check all four directions: horizontal, vertical, diagonal (both ways)
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal \
               checkDirection(row, col, player, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param player The player to check for
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        // Win condition: 5 consecutive pieces
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param player The player to check for
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return Number of consecutive pieces found
     */
    private int countInDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
            if (board[r][c] == player) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
    
    /**
     * Updates the game board with a player's move.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param player The player making the move
     */
    public void updateBoard(int row, int col, int player) {
        board[row][col] = player;
    }
    
    /**
     * Checks if the board is full (no more moves possible).
     * 
     * @return true if the board is full, false otherwise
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