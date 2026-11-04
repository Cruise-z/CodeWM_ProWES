/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty spaces.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within board boundaries and the cell is empty.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return True if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if a player has won the game after making a move.
     * This method checks all directions (horizontal, vertical, diagonal)
     * from the last move position to see if there's a line of five or more stones.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerSymbol The symbol representing the player who made the move.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check all four directions: horizontal, vertical, and two diagonals
        return checkDirection(row, col, playerSymbol, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerSymbol, 1, 0) ||   // Vertical
               checkDirection(row, col, playerSymbol, 1, 1) ||   // Diagonal \
               checkDirection(row, col, playerSymbol, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param playerSymbol The symbol to check for.
     * @param deltaRow Row increment for direction checking.
     * @param deltaCol Column increment for direction checking.
     * @return True if a line of five or more consecutive symbols is found in this direction.
     */
    private boolean checkDirection(int row, int col, char playerSymbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the current stone
        
        // Check in the positive direction
        count += countInDirection(row, col, playerSymbol, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, playerSymbol, -deltaRow, -deltaCol);
        
        // If we have 5 or more consecutive stones, the player wins
        return count >= 5;
    }
    
    /**
     * Counts consecutive stones in one direction from a starting position.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param playerSymbol The symbol to count.
     * @param deltaRow Row increment for direction checking.
     * @param deltaCol Column increment for direction checking.
     * @return Number of consecutive matching symbols in this direction.
     */
    private int countInDirection(int row, int col, char playerSymbol, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == playerSymbol) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Updates the game board with a player's move.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @param playerSymbol The symbol representing the player making the move.
     * @return True if the move was successfully placed, false otherwise.
     */
    public boolean placeMove(int row, int col, char playerSymbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = playerSymbol;
        return true;
    }
}