/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It defines valid moves and win conditions.
 */
public class Rules {
    
    /** The size of the game board (n x n). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     * A move is valid if it's within the board boundaries and the position is empty.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the move is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five of their marks in a row horizontally, vertically, or diagonally.
     *
     * @param player The player ID (1 or 2) to check for a win.
     * @param row The row index of the last move made.
     * @param col The column index of the last move made.
     * @return true if the specified player has won, false otherwise.
     */
    public boolean checkWinCondition(int player, int row, int col) {
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(player, row, col, 0, 1) ||   // Horizontal
               checkDirection(player, row, col, 1, 0) ||   // Vertical
               checkDirection(player, row, col, 1, 1) ||   // Diagonal \
               checkDirection(player, row, col, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a given direction.
     *
     * @param player The player ID (1 or 2) to check for a win.
     * @param row The starting row index.
     * @param col The starting column index.
     * @param deltaRow The row increment for each step in the direction.
     * @param deltaCol The column increment for each step in the direction.
     * @return true if a winning sequence is found, false otherwise.
     */
    private boolean checkDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move
        
        // Check in the positive direction
        count += countInDirection(player, row, col, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(player, row, col, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive marks in one direction.
     *
     * @param player The player ID (1 or 2) to check for a win.
     * @param row The starting row index.
     * @param col The starting column index.
     * @param deltaRow The row increment for each step in the direction.
     * @param deltaCol The column increment for each step in the direction.
     * @return The number of consecutive marks in the specified direction.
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
     * Applies a move to the game board.
     *
     * @param player The player ID (1 or 2) making the move.
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move was successfully applied, false otherwise.
     */
    public boolean applyMove(int player, int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = player;
        return true;
    }
}