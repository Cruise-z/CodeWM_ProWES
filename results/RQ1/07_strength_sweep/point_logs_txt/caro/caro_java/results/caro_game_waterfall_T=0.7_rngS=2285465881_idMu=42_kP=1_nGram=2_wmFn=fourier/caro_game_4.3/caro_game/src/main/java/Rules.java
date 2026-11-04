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
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row the last move row
     * @param col the last move column
     * @param player the player to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Place the move on the board temporarily for checking
        board[row][col] = player;
        
        // Check horizontal, vertical, and diagonal lines for five consecutive stones
        boolean horizontal = checkDirection(row, col, 0, 1, player);
        boolean vertical = checkDirection(row, col, 1, 0, player);
        boolean diagonal1 = checkDirection(row, col, 1, 1, player);
        boolean diagonal2 = checkDirection(row, col, 1, -1, player);
        
        // Revert the temporary move
        board[row][col] = 0;
        
        return horizontal || vertical || diagonal1 || diagonal2;
    }
    
    /**
     * Helper method to check if there are five consecutive stones in a given direction.
     * 
     * @param row starting row
     * @param col starting column
     * @param deltaRow row increment for direction
     * @param deltaCol column increment for direction
     * @param player the player to check for
     * @return true if there are five consecutive stones in that direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current stone
        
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