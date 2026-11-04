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
        if (playerSymbol == ' ') {
            return false;
        }
        
        // Store the player symbol temporarily
        char originalSymbol = board[row][col];
        board[row][col] = playerSymbol;
        
        boolean win = checkDirection(row, col, playerSymbol, 0, 1) ||  // Horizontal
                      checkDirection(row, col, playerSymbol, 1, 0) ||  // Vertical
                      checkDirection(row, col, playerSymbol, 1, 1) ||  // Diagonal \
                      checkDirection(row, col, playerSymbol, 1, -1);   // Diagonal /
        
        // Restore the original symbol
        board[row][col] = originalSymbol;
        
        return win;
    }
    
    /**
     * Helper method to check for winning condition in a specific direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param playerSymbol The symbol of the player to check
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return true if a winning sequence is found in this direction, false otherwise
     */
    private boolean checkDirection(int row, int col, char playerSymbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the current position
        
        // Check in positive direction
        count += countInDirection(row, col, playerSymbol, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, playerSymbol, -deltaRow, -deltaCol);
        
        return count >= 5; // Win condition: 5 in a row
    }
    
    /**
     * Helper method to count consecutive symbols in one direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param playerSymbol The symbol of the player to check
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return Number of consecutive symbols found in the specified direction
     */
    private int countInDirection(int row, int col, char playerSymbol, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < DEFAULT_BOARD_SIZE && c >= 0 && c < DEFAULT_BOARD_SIZE) {
            if (board[r][c] == playerSymbol) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
}