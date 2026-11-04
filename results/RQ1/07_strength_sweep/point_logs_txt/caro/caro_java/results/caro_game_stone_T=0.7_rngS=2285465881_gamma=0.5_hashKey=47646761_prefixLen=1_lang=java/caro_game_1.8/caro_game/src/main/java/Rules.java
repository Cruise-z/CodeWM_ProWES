/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the specified player has won the game after making a move.
     * A player wins by getting five consecutive marks in a row, column, or diagonal.
     *
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param playerId The ID of the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerId) {
        // Check all four directions: horizontal, vertical, and two diagonals
        return checkDirection(row, col, playerId, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerId, 1, 0) ||   // Vertical
               checkDirection(row, col, playerId, 1, 1) ||   // Diagonal /
               checkDirection(row, col, playerId, 1, -1);    // Diagonal \
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row Starting row position
     * @param col Starting column position
     * @param playerId The player ID to check for
     * @param deltaRow Row increment for the direction
     * @param deltaCol Column increment for the direction
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in the positive direction
        count += countInDirection(row, col, playerId, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, playerId, -deltaRow, -deltaCol);
        
        // If we have 5 or more pieces in a line, the player has won
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     *
     * @param row Starting row position
     * @param col Starting column position
     * @param playerId The player ID to check for
     * @param deltaRow Row increment for the direction
     * @param deltaCol Column increment for the direction
     * @return Number of consecutive pieces found in the specified direction
     */
    private int countInDirection(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE) {
            if (board[currentRow][currentCol] == playerId) {
                count++;
                currentRow += deltaRow;
                currentCol += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
    
    /**
     * Updates the board with a player's move.
     * This method should be called after validating the move.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param playerId The ID of the player making the move
     */
    public void makeMove(int row, int col, int playerId) {
        board[row][col] = playerId;
    }
}