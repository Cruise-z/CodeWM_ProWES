/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * 
     * @param row The row coordinate where the move is attempted
     * @param col The column coordinate where the move is attempted
     * @param playerNumber The player number attempting the move (1 or 2)
     * @return True if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, int playerNumber) {
        // Check if coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // In a more complex implementation, additional rules could be checked here
        // For now, we only check boundaries and occupied positions
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param playerNumber The player number to check for victory (1 or 2)
     * @return True if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerNumber) {
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, playerNumber, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerNumber, 1, 0) ||   // Vertical
               checkDirection(row, col, playerNumber, 1, 1) ||   // Diagonal \
               checkDirection(row, col, playerNumber, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param playerNumber The player number to check
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return True if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int playerNumber, int deltaRow, int deltaCol) {
        int count = 1; // Count includes the last move
        
        // Check in positive direction
        count += countInDirection(row, col, playerNumber, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, playerNumber, -deltaRow, -deltaCol);
        
        // A win occurs when 5 or more consecutive pieces are aligned
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param playerNumber The player number to count
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return Number of consecutive pieces found
     */
    private int countInDirection(int row, int col, int playerNumber, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == playerNumber) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Updates the game board with a player's move.
     * 
     * @param row The row coordinate where the move is made
     * @param col The column coordinate where the move is made
     * @param playerNumber The player number making the move (1 or 2)
     */
    public void makeMoveOnBoard(int row, int col, int playerNumber) {
        board[row][col] = playerNumber;
    }
}