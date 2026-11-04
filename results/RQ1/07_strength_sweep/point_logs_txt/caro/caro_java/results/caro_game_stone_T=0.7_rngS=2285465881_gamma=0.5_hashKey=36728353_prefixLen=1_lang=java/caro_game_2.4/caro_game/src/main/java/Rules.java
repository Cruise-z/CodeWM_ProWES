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
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is empty (contains no piece)
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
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
     * Checks if a player has won the game.
     * A player wins by getting five of their pieces in a row horizontally,
     * vertically, or diagonally.
     *
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param player The player who made the last move (1 or 2)
     * @return True if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check all four directions: horizontal, vertical, diagonal down-right, diagonal down-left
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal down-right
               checkDirection(row, col, player, 1, -1);    // Diagonal down-left
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param player The player to check for
     * @param deltaRow Row increment for the direction
     * @param deltaCol Column increment for the direction
     * @return True if a winning sequence is found, false otherwise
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
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param player The player to check for
     * @param deltaRow Row increment for the direction
     * @param deltaCol Column increment for the direction
     * @return Number of consecutive pieces in the specified direction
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
     * Places a piece on the board at the specified coordinates.
     * This method assumes the move is valid and doesn't perform validation.
     *
     * @param row The row coordinate to place the piece
     * @param col The column coordinate to place the piece
     * @param player The player placing the piece (1 or 2)
     */
    public void placePiece(int row, int col, int player) {
        board[row][col] = player;
    }
}