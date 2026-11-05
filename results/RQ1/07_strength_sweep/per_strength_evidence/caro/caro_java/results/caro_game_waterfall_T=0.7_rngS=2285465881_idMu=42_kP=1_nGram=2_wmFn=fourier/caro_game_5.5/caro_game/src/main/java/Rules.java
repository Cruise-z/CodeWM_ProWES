/**
 * Rules class encapsulates the core game rules for Caro.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     *
     * @param row the row index of the move
     * @param col the column index of the move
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
        
        // Check if the player is valid (only 1 or 2)
        if (player != 1 && player != 2) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     *
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @param player the player to check for victory
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Validate player
        if (player != 1 && player != 2) {
            return false;
        }
        
        // Validate position
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Place the move on the board temporarily for checking
        board[row][col] = player;
        
        // Check horizontal, vertical, and diagonal lines for five in a row
        boolean horizontal = checkDirection(row, col, 0, 1, player);
        boolean vertical = checkDirection(row, col, 1, 0, player);
        boolean diagonal1 = checkDirection(row, col, 1, 1, player);
        boolean diagonal2 = checkDirection(row, col, 1, -1, player);
        
        // Revert the temporary move
        board[row][col] = 0;
        
        return horizontal || vertical || diagonal1 || diagonal2;
    }
    
    /**
     * Helper method to check if there are five consecutive pieces in a given direction.
     *
     * @param row the starting row
     * @param col the starting column
     * @param deltaRow the row increment for direction
     * @param deltaCol the column increment for direction
     * @param player the player to check for
     * @return true if there are five consecutive pieces in that direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current piece
        
        // Check in positive direction
        int r = row + deltaRow;
        int c = col + deltaCol;
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE && board[r][c] == player) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }
        
        // Check in negative direction
        r = row - deltaRow;
        c = col - deltaCol;
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE && board[r][c] == player) {
            count++;
            r -= deltaRow;
            c -= deltaCol;
        }
        
        return count >= 5;
    }
}