/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /**
     * Constructor initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     *
     * @param row The row index of the position to validate.
     * @param col The column index of the position to validate.
     * @return true if the move is valid, false otherwise.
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
     * Checks if the current player has won the game.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the last move (1 or 2).
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal \
               checkDirection(row, col, player, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for winning condition in a specific direction.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the last move (1 or 2).
     * @param deltaRow The row increment for the direction check.
     * @param deltaCol The column increment for the direction check.
     * @return true if a winning sequence is found in the specified direction, false otherwise.
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move
        
        // Check in positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        return count >= 5; // Win condition: 5 in a row
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     *
     * @param row The starting row index.
     * @param col The starting column index.
     * @param player The player whose pieces we're counting.
     * @param deltaRow The row increment for the direction check.
     * @param deltaCol The column increment for the direction check.
     * @return The number of consecutive pieces in the specified direction.
     */
    private int countInDirection(int row, int col, int player, int deltaRow, int deltaCol) {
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
     *
     * @param row The row index where the piece is placed.
     * @param col The column index where the piece is placed.
     * @param player The player placing the piece (1 or 2).
     */
    public void placePiece(int row, int col, int player) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
        }
    }
}