/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** Game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /**
     * Constructor initializes an empty game board.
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
     * Checks if a move is valid according to the Caro game rules.
     * 
     * @param row The row index where the move is attempted.
     * @param col The column index where the move is attempted.
     * @param symbol The symbol ('X' or 'O') attempting the move.
     * @return True if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col, char symbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // In a more complex implementation, additional rules could be checked here
        // For now, we only check bounds and occupancy
        return true;
    }
    
    /**
     * Places a symbol on the board at the specified position.
     * 
     * @param row The row index where the symbol is placed.
     * @param col The column index where the symbol is placed.
     * @param symbol The symbol ('X' or 'O') to place on the board.
     */
    public void placeSymbol(int row, int col, char symbol) {
        if (isValidMove(row, col, symbol)) {
            board[row][col] = symbol;
        }
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param symbol The symbol ('X' or 'O') of the player to check for win.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char symbol) {
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (checkLine(i, j, 0, 1, symbol)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (checkLine(i, j, 1, 0, symbol)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (checkLine(i, j, 1, 1, symbol)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (checkLine(i, j, 1, -1, symbol)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if a line of symbols exists in a given direction.
     * 
     * @param startRow Starting row index.
     * @param startCol Starting column index.
     * @param deltaRow Row increment per step.
     * @param deltaCol Column increment per step.
     * @param symbol The symbol to check for.
     * @return True if a line of five consecutive symbols is found, false otherwise.
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol, char symbol) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check if current position is within board boundaries
            if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
                return false;
            }
            
            // Check if current position matches the symbol
            if (board[row][col] != symbol) {
                return false;
            }
        }
        return true;
    }
}