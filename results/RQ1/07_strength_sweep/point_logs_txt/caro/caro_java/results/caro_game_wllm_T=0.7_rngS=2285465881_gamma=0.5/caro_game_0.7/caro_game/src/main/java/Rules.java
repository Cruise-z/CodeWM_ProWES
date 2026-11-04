/**
 * Rules class implements the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array */
    private final char[][] board;
    
    /** Current player symbol (used for win condition checking) */
    private char currentPlayer;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = ' ';
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param row The row index where the move is attempted
     * @param col The column index where the move is attempted
     * @param playerSymbol The symbol of the player making the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, char playerSymbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // Check if it's the player's turn (simplified check)
        // In a full implementation, this might involve tracking turns
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol of the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Store the current player symbol for win condition checking
        this.currentPlayer = playerSymbol;
        
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, 0, 1) ||   // Horizontal
               checkDirection(row, col, 1, 0) ||   // Vertical
               checkDirection(row, col, 1, 1) ||   // Diagonal /
               checkDirection(row, col, 1, -1);    // Diagonal \
    }
    
    /**
     * Helper method to check win condition in a specific direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return true if five consecutive matching symbols are found in the direction
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count includes the current position
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Counts consecutive matching symbols in one direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return number of consecutive matching symbols found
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
     * Places a player's symbol on the board at the specified position.
     * 
     * @param row The row index where to place the symbol
     * @param col The column index where to place the symbol
     * @param playerSymbol The symbol of the player making the move
     */
    public void placeSymbol(int row, int col, char playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
        }
    }
    
    /**
     * Gets the symbol at a specific position on the board.
     * 
     * @param row The row index
     * @param col The column index
     * @return The symbol at the specified position
     */
    public char getSymbolAt(int row, int col) {
        if (row >= 0 && row < DEFAULT_BOARD_SIZE && col >= 0 && col < DEFAULT_BOARD_SIZE) {
            return board[row][col];
        }
        return ' '; // Return empty space for invalid positions
    }
}