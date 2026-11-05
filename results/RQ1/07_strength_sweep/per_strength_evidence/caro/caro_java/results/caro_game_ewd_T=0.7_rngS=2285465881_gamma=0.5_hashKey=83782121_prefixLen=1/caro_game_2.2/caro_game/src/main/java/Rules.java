/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board represented as a 2D array of integers. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /** 
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with 0s (empty cells)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = 0;
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     *
     * @param row The row coordinate of the move.
     * @param col The column coordinate of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the game has been won by a player.
     *
     * @param row The row coordinate of the last move.
     * @param col The column coordinate of the last move.
     * @param player The player who made the last move (1 or 2).
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, int player) {
        if (player != 1 && player != 2) {
            return false;
        }
        
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal /
               checkDirection(row, col, player, 1, -1);    // Diagonal \
    }
    
    /**
     * Helper method to check for winning condition in a specific direction.
     *
     * @param row Starting row coordinate.
     * @param col Starting column coordinate.
     * @param player The player to check for.
     * @param deltaRow Row increment for direction.
     * @param deltaCol Column increment for direction.
     * @return true if a winning sequence is found in the specified direction.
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
     * Helper method to count consecutive pieces in one direction.
     *
     * @param row Starting row coordinate.
     * @param col Starting column coordinate.
     * @param player The player to count.
     * @param deltaRow Row increment for direction.
     * @param deltaCol Column increment for direction.
     * @return Number of consecutive pieces in the specified direction.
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
     * Places a piece on the board for the specified player at the given coordinates.
     *
     * @param row The row coordinate.
     * @param col The column coordinate.
     * @param player The player making the move (1 or 2).
     * @return true if the piece was placed successfully, false otherwise.
     */
    public boolean placePiece(int row, int col, int player) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = player;
        return true;
    }
}