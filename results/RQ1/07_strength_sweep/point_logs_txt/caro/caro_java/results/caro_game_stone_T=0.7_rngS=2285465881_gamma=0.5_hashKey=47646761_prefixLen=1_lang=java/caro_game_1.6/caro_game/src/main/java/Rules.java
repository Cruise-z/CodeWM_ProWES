/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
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
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param row The row position to validate
     * @param col The column position to validate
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
     * 
     * @param row The row position of the last move
     * @param col The column position of the last move
     * @param playerNumber The player number (1 or 2) who made the last move
     * @return True if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerNumber) {
        // Check all four directions: horizontal, vertical, and two diagonals
        return checkDirection(row, col, playerNumber, 0, 1) || // Horizontal
               checkDirection(row, col, playerNumber, 1, 0) || // Vertical
               checkDirection(row, col, playerNumber, 1, 1) || // Diagonal /
               checkDirection(row, col, playerNumber, 1, -1);   // Diagonal \
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param playerNumber The player number to check for
     * @param deltaRow Row increment for direction
     * @param deltaCol Column increment for direction
     * @return True if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int playerNumber, int deltaRow, int deltaCol) {
        int count = 1; // Count includes the current position
        
        // Check in positive direction
        count += countInDirection(row, col, playerNumber, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, playerNumber, -deltaRow, -deltaCol);
        
        // A win occurs when there are 5 consecutive pieces
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param playerNumber The player number to count
     * @param deltaRow Row increment for direction
     * @param deltaCol Column increment for direction
     * @return Number of consecutive pieces in the specified direction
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
     * @param row The row position where the move is made
     * @param col The column position where the move is made
     * @param playerNumber The player number making the move
     */
    public void makeMove(int row, int col, int playerNumber) {
        board[row][col] = playerNumber;
    }
}