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
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @param player The player making the move (1 or 2)
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, int player) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // In Caro game, any empty position is valid for a move
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param player The player to check for winning condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Place the move on the board temporarily for checking
        board[row][col] = player;
        
        boolean win = checkDirection(row, col, player, 0, 1) ||   // Horizontal
                      checkDirection(row, col, player, 1, 0) ||   // Vertical
                      checkDirection(row, col, player, 1, 1) ||   // Diagonal \
                      checkDirection(row, col, player, 1, -1);    // Diagonal /
        
        // Remove the temporary move
        board[row][col] = 0;
        
        return win;
    }
    
    /**
     * Helper method to check for winning condition in a specific direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param player The player to check
     * @param deltaRow Row increment for direction
     * @param deltaCol Column increment for direction
     * @return true if there are 5 consecutive marks in this direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive marks in one direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param player The player to check
     * @param deltaRow Row increment for direction
     * @param deltaCol Column increment for direction
     * @return Number of consecutive marks in this direction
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
}