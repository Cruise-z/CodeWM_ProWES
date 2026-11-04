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
     * This method checks for five consecutive symbols in a row, column, or diagonal.
     *
     * @param playerSymbol The symbol of the player who just made a move.
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol, int row, int col) {
        // Check horizontal line
        if (checkLine(playerSymbol, row, col, 0, 1)) {
            return true;
        }
        
        // Check vertical line
        if (checkLine(playerSymbol, row, col, 1, 0)) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkLine(playerSymbol, row, col, 1, 1)) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        return checkLine(playerSymbol, row, col, 1, -1);
    }
    
    /**
     * Helper method to check for five consecutive symbols along a specific direction.
     *
     * @param playerSymbol The symbol to check for.
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment per step.
     * @param deltaCol Column increment per step.
     * @return True if five consecutive symbols are found, false otherwise.
     */
    private boolean checkLine(char playerSymbol, int row, int col, int deltaRow, int deltaCol) {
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
        
        // Reset to starting position and count in the negative direction
        currentRow = row - deltaRow;
        currentCol = col - deltaCol;
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == playerSymbol) {
            count++;
            currentRow -= deltaRow;
            currentCol -= deltaCol;
        }
        
        // Return true if we have at least 5 consecutive symbols
        return count >= 5;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     * This method assumes the move is valid.
     *
     * @param playerSymbol The symbol to place on the board.
     * @param row The row index where the symbol will be placed.
     * @param col The column index where the symbol will be placed.
     */
    public void placeSymbol(char playerSymbol, int row, int col) {
        board[row][col] = playerSymbol;
    }
}