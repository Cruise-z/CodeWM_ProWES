/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board size - default is 19x19 */
    private static final int BOARD_SIZE = 19;
    
    /** The winning line length - default is 5 in a row */
    private static final int WINNING_LINE_LENGTH = 5;
    
    /** The game board represented as a 2D array */
    private final int[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * A move is valid if it's within the board boundaries and the position is empty.
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting WINNING_LINE_LENGTH pieces in a row horizontally,
     * vertically, or diagonally.
     *
     * @param player The player ID (1 or 2)
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player, int row, int col) {
        // Validate player ID
        if (player != 1 && player != 2) {
            return false;
        }
        
        // Validate position
        if (!isValidMove(row, col)) {
            return false;
        }
        
        // Check all four directions: horizontal, vertical, diagonal down-right, diagonal down-left
        return checkDirection(player, row, col, 0, 1) ||   // Horizontal
               checkDirection(player, row, col, 1, 0) ||   // Vertical
               checkDirection(player, row, col, 1, 1) ||   // Diagonal down-right
               checkDirection(player, row, col, 1, -1);    // Diagonal down-left
    }
    
    /**
     * Helper method to check if a player has formed a winning line in a specific direction.
     *
     * @param player The player ID (1 or 2)
     * @param row The starting row index
     * @param col The starting column index
     * @param deltaRow The row increment for each step in the direction
     * @param deltaCol The column increment for each step in the direction
     * @return true if the player has formed a winning line in this direction, false otherwise
     */
    private boolean checkDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move
        
        // Check in positive direction
        count += countInDirection(player, row, col, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(player, row, col, -deltaRow, -deltaCol);
        
        return count >= WINNING_LINE_LENGTH;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     *
     * @param player The player ID (1 or 2)
     * @param row The starting row index
     * @param col The starting column index
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @return The number of consecutive pieces of the player in this direction
     */
    private int countInDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == player) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Places a piece on the board for the specified player at the given position.
     * This method assumes the move has already been validated.
     *
     * @param player The player ID (1 or 2)
     * @param row The row index where the piece will be placed
     * @param col The column index where the piece will be placed
     */
    public void placePiece(int player, int row, int col) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
        }
    }
}