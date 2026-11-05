/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board size - standard Caro game is 15x15 */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array */
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param playerNumber The player number (1 or 2) making the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, int playerNumber) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // Check if player number is valid (1 or 2)
        if (playerNumber != 1 && playerNumber != 2) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if a player has won the game by getting five consecutive stones in a row,
     * column, or diagonal.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param playerNumber The player number (1 or 2) who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerNumber) {
        // Validate player number
        if (playerNumber != 1 && playerNumber != 2) {
            return false;
        }
        
        // Place the stone temporarily on the board for checking
        board[row][col] = playerNumber;
        
        // Check horizontal
        if (checkDirection(row, col, 0, 1, playerNumber)) {
            board[row][col] = 0; // Reset the board
            return true;
        }
        
        // Check vertical
        if (checkDirection(row, col, 1, 0, playerNumber)) {
            board[row][col] = 0; // Reset the board
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(row, col, 1, 1, playerNumber)) {
            board[row][col] = 0; // Reset the board
            return true;
        }
        
        // Check diagonal (top-right to bottom-left)
        if (checkDirection(row, col, 1, -1, playerNumber)) {
            board[row][col] = 0; // Reset the board
            return true;
        }
        
        // Reset the board if no win condition is met
        board[row][col] = 0;
        return false;
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param playerNumber The player number to check for
     * @return true if five consecutive stones of the player are found, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int playerNumber) {
        int count = 1; // Count includes the initial position
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, playerNumber);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, playerNumber);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     * 
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param playerNumber The player number to check for
     * @return Number of consecutive stones found in the specified direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, int playerNumber) {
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
}