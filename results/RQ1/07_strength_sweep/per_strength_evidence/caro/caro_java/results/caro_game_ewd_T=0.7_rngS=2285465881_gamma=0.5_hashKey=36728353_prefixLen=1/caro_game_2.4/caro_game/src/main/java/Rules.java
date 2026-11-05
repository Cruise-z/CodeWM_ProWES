/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks for win conditions.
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
     * Checks if a move is valid according to Caro game rules.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is empty (contains no piece)
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five consecutive pieces in a row,
     * column, or diagonal.
     *
     * @param player The player number (1 or 2) to check for win
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player, int row, int col) {
        // Check for five consecutive pieces in all directions
        return checkDirection(player, row, col, 0, 1) ||   // Horizontal
               checkDirection(player, row, col, 1, 0) ||   // Vertical
               checkDirection(player, row, col, 1, 1) ||   // Diagonal /
               checkDirection(player, row, col, 1, -1);    // Diagonal \
    }
    
    /**
     * Helper method to check for consecutive pieces in a given direction.
     *
     * @param player The player number (1 or 2) to check for
     * @param row The starting row coordinate
     * @param col The starting column coordinate
     * @param deltaRow The row increment for checking consecutive pieces
     * @param deltaCol The column increment for checking consecutive pieces
     * @return true if there are five consecutive pieces in the specified direction, false otherwise
     */
    private boolean checkDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in positive direction
        count += countConsecutive(player, row, col, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countConsecutive(player, row, col, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     *
     * @param player The player number (1 or 2) to check for
     * @param row The starting row coordinate
     * @param col The starting column coordinate
     * @param deltaRow The row increment for checking consecutive pieces
     * @param deltaCol The column increment for checking consecutive pieces
     * @return the number of consecutive pieces found in the specified direction
     */
    private int countConsecutive(int player, int row, int col, int deltaRow, int deltaCol) {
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
     * Places a piece on the board for the specified player at the given coordinates.
     * Assumes the move is valid (should be validated before calling this method).
     *
     * @param player The player number (1 or 2) placing the piece
     * @param row The row coordinate where the piece is placed
     * @param col The column coordinate where the piece is placed
     */
    public void placePiece(int player, int row, int col) {
        board[row][col] = player;
    }
}