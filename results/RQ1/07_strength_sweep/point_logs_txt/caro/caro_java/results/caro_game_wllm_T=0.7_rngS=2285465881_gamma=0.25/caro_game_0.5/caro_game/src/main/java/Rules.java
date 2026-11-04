/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /** The current player who is about to make a move. */
    private int currentPlayer;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new int[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 1; // Player 1 starts the game
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * 
     * @param row The row coordinate where the move is attempted
     * @param col The column coordinate where the move is attempted
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the current player has won the game.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col) {
        // Check for win in all four directions: horizontal, vertical, diagonal
        return checkDirection(row, col, 0, 1) || // Horizontal
               checkDirection(row, col, 1, 0) || // Vertical
               checkDirection(row, col, 1, 1) || // Diagonal /
               checkDirection(row, col, 1, -1);   // Diagonal \
    }
    
    /**
     * Helper method to check for winning pattern in a specific direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param deltaRow Row increment for checking direction
     * @param deltaCol Column increment for checking direction
     * @return true if a winning pattern is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move itself
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol);
        
        // Win condition is 5 in a row
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param deltaRow Row increment for checking direction
     * @param deltaCol Column increment for checking direction
     * @return number of consecutive pieces in the given direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < DEFAULT_BOARD_SIZE &&
               currentCol >= 0 && currentCol < DEFAULT_BOARD_SIZE &&
               board[currentRow][currentCol] == currentPlayer) {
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
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        return true;
    }
    
    /**
     * Switches the current player for the next turn.
     */
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
    }
    
    /**
     * Gets the current player.
     * 
     * @return The current player number (1 or 2)
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }
}