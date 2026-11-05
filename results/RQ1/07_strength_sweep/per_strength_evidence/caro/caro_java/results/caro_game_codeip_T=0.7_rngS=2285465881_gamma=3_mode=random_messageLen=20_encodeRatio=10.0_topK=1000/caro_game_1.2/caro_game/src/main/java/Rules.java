/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 19;
    
    /** Game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /**
     * Constructor initializes the game board with empty spaces.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty spaces.
     * Each cell is initialized to a space character ' '.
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
     * @param row The row index of the position to validate
     * @param col The column index of the position to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five of their symbols in a row horizontally, vertically, or diagonally.
     *
     * @return true if there's a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (checkLine(i, j, 0, 1)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (checkLine(i, j, 1, 0)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (checkLine(i, j, 1, 1)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (checkLine(i, j, 1, -1)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there are five consecutive identical symbols in a line.
     *
     * @param startRow Starting row index
     * @param startCol Starting column index
     * @param deltaRow Row increment for each step in the line
     * @param deltaCol Column increment for each step in the line
     * @return true if five consecutive identical symbols are found, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol) {
        char firstSymbol = board[startRow][startCol];
        
        // Skip if the first cell is empty
        if (firstSymbol == ' ') {
            return false;
        }
        
        // Check five consecutive cells in the given direction
        for (int i = 1; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check bounds
            if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
                return false;
            }
            
            // Check if symbol matches
            if (board[row][col] != firstSymbol) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Places a symbol on the board at the specified position.
     * This method assumes the move is already validated.
     *
     * @param row The row index where the symbol should be placed
     * @param col The column index where the symbol should be placed
     * @param symbol The symbol ('X' or 'O') to place on the board
     */
    public void placeSymbol(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}