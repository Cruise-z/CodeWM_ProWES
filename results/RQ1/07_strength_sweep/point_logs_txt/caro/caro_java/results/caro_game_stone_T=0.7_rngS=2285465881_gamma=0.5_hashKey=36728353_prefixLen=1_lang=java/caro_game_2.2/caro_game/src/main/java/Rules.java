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
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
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
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // Check if player is valid (1 or 2)
        if (player != 1 && player != 2) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     *
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param player The player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check for win in all four directions: horizontal, vertical, diagonal down-right, diagonal down-left
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal down-right
               checkDirection(row, col, player, 1, -1);    // Diagonal down-left
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row The starting row coordinate
     * @param col The starting column coordinate
     * @param player The player to check for
     * @param deltaRow The row increment for the direction
     * @param deltaCol The column increment for the direction
     * @return true if a winning sequence exists in this direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        return count >= 5; // Win condition: 5 in a row
    }
    
    /**
     * Helper method to count pieces in one direction from a starting point.
     *
     * @param row The starting row coordinate
     * @param col The starting column coordinate
     * @param player The player to check for
     * @param deltaRow The row increment for the direction
     * @param deltaCol The column increment for the direction
     * @return The number of consecutive pieces of the specified player in this direction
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