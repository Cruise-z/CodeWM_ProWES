/**
 * Rules class defines the core rules of the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The size of the game board (15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final String[][] board;
    
    /**
     * Constructor initializes the game board with empty cells.
     */
    public Rules() {
        this.board = new String[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty strings
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = "";
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     * 
     * @param row The row index where the move is attempted.
     * @param col The column index where the move is attempted.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col].isEmpty();
    }
    
    /**
     * Checks if a player has won the game after making a move.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the move.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, String player) {
        // Place the player's stone on the board temporarily for checking
        board[row][col] = player;
        
        // Check horizontal, vertical, and diagonal lines for five consecutive stones
        boolean horizontal = checkDirection(row, col, 0, 1, player);
        boolean vertical = checkDirection(row, col, 1, 0, player);
        boolean diagonal1 = checkDirection(row, col, 1, 1, player);
        boolean diagonal2 = checkDirection(row, col, 1, -1, player);
        
        // Restore the board state
        board[row][col] = "";
        
        return horizontal || vertical || diagonal1 || diagonal2;
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     * 
     * @param row The starting row index.
     * @param col The starting column index.
     * @param deltaRow The row increment for each step.
     * @param deltaCol The column increment for each step.
     * @param player The player whose stones we're checking for.
     * @return true if there are five consecutive stones in the specified direction, false otherwise.
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, String player) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, player);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, player);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     * 
     * @param row The starting row index.
     * @param col The starting column index.
     * @param deltaRow The row increment for each step.
     * @param deltaCol The column increment for each step.
     * @param player The player whose stones we're counting.
     * @return The number of consecutive stones in the specified direction.
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, String player) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
            if (board[r][c].equals(player)) {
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