/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /** 
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with 0s (empty positions)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = 0;
            }
        }
    }

    /**
     * Checks if a move is valid according to the game rules.
     *
     * @param row The row position to check.
     * @param col The column position to check.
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
     * Checks if a player has won the game.
     * A player wins by getting five of their pieces in a row horizontally,
     * vertically, or diagonally.
     *
     * @param player The player to check for victory (1 or 2).
     * @param row The row position of the last move.
     * @param col The column position of the last move.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int player, int row, int col) {
        if (player != 1 && player != 2) {
            return false;
        }
        
        // Check all four directions: horizontal, vertical, and two diagonals
        return checkDirection(player, row, col, 0, 1) ||  // Horizontal
               checkDirection(player, row, col, 1, 0) ||  // Vertical
               checkDirection(player, row, col, 1, 1) ||  // Diagonal /
               checkDirection(player, row, col, 1, -1);   // Diagonal \
    }
    
    /**
     * Helper method to check if there are 5 consecutive pieces in a specific direction.
     *
     * @param player The player to check for.
     * @param row The starting row position.
     * @param col The starting column position.
     * @param deltaRow The row increment for the direction check.
     * @param deltaCol The column increment for the direction check.
     * @return true if there are 5 consecutive pieces in the specified direction, false otherwise.
     */
    private boolean checkDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in the positive direction
        count += countInDirection(player, row, col, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(player, row, col, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     *
     * @param player The player to check for.
     * @param row The starting row position.
     * @param col The starting column position.
     * @param deltaRow The row increment for the direction check.
     * @param deltaCol The column increment for the direction check.
     * @return The number of consecutive pieces in the specified direction.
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
     *
     * @param player The player placing the piece (1 or 2).
     * @param row The row position to place the piece.
     * @param col The column position to place the piece.
     * @return true if the piece was placed successfully, false otherwise.
     */
    public boolean placePiece(int player, int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = player;
        return true;
    }
}