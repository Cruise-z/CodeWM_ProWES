/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 19;
    private final int[][] board;
    
    /** 
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within bounds and the cell is empty.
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
        
        // Check if the cell is empty (0 represents empty cell)
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game after making a move.
     * A player wins by getting five of their pieces in a row horizontally,
     * vertically, or diagonally.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the last move (1 or 2).
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check all four directions: horizontal, vertical, and two diagonals
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal /
               checkDirection(row, col, player, 1, -1);    // Diagonal \
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param player The player to check for.
     * @param deltaRow Row increment for direction.
     * @param deltaCol Column increment for direction.
     * @return true if a sequence of 5 consecutive pieces is found, false otherwise.
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in the positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param player The player to count.
     * @param deltaRow Row increment for direction.
     * @param deltaCol Column increment for direction.
     * @return Number of consecutive pieces in the given direction.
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
     * This method assumes the move is already validated.
     *
     * @param row The row index where the piece is placed.
     * @param col The column index where the piece is placed.
     * @param player The player who places the piece (1 or 2).
     */
    public void placePiece(int row, int col, int player) {
        board[row][col] = player;
    }
}