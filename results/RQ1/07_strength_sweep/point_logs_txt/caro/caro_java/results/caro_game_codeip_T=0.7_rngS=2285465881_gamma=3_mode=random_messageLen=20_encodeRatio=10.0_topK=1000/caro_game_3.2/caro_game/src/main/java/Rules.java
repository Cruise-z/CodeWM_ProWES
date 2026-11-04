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
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five or more of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @param playerSymbol The symbol representing the player to check for victory.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check all possible winning patterns
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == playerSymbol) {
                    // Check horizontal pattern
                    if (checkDirection(i, j, 0, 1, playerSymbol)) {
                        return true;
                    }
                    // Check vertical pattern
                    if (checkDirection(i, j, 1, 0, playerSymbol)) {
                        return true;
                    }
                    // Check diagonal pattern (top-left to bottom-right)
                    if (checkDirection(i, j, 1, 1, playerSymbol)) {
                        return true;
                    }
                    // Check diagonal pattern (top-right to bottom-left)
                    if (checkDirection(i, j, 1, -1, playerSymbol)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check if a sequence of symbols exists in a specific direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment for each step in the direction.
     * @param deltaCol Column increment for each step in the direction.
     * @param playerSymbol Symbol to check for.
     * @return True if a sequence of five or more symbols exists in this direction, false otherwise.
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 0;
        int currentRow = row;
        int currentCol = col;
        
        // Count in the positive direction
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == playerSymbol) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        // Reset and count in the negative direction
        currentRow = row - deltaRow;
        currentCol = col - deltaCol;
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == playerSymbol) {
            count++;
            currentRow -= deltaRow;
            currentCol -= deltaCol;
        }
        
        // If we found at least 5 consecutive symbols, the player has won
        return count >= 5;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     * This method assumes the move is already validated.
     *
     * @param row The row index where the symbol will be placed.
     * @param col The column index where the symbol will be placed.
     * @param playerSymbol The symbol to place on the board.
     */
    public void placeSymbol(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
}