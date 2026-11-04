/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /** The current player's symbol (used for win condition checking). */
    private char currentPlayerSymbol;
    
    /**
     * Constructor initializes the game board with empty spaces.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates whether a move is allowed at the specified position.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return True if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five or more of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the current player.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char symbol) {
        // Store the current symbol for win condition checking
        this.currentPlayerSymbol = symbol;
        
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, 0, 1) ||   // Horizontal
               checkDirection(row, col, 1, 0) ||   // Vertical
               checkDirection(row, col, 1, 1) ||   // Diagonal \
               checkDirection(row, col, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment for the direction.
     * @param deltaCol Column increment for the direction.
     * @return True if a winning sequence is found, false otherwise.
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count includes the current position
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol);
        
        // Return true if we have 5 or more consecutive symbols
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive symbols in a given direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment for the direction.
     * @param deltaCol Column increment for the direction.
     * @return Number of consecutive symbols in the given direction.
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
            if (board[r][c] == currentPlayerSymbol) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
    
    /**
     * Places a symbol on the board at the specified position.
     *
     * @param row The row index where the symbol is placed.
     * @param col The column index where the symbol is placed.
     * @param symbol The symbol to place on the board.
     * @return True if the symbol was placed successfully, false otherwise.
     */
    public boolean placeSymbol(int row, int col, char symbol) {
        if (isValidMove(row, col)) {
            board[row][col] = symbol;
            return true;
        }
        return false;
    }
}