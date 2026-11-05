/**
 * Rules class defines the core rules of the Caro game.
 * It handles validation of moves and checking win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Constructs a new Rules instance with a default-sized game board.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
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
     * Checks if a move at the specified position is valid.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Records a move on the game board.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the move was successfully recorded, false otherwise
     */
    public boolean recordMove(int row, int col, char playerSymbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = playerSymbol;
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check rows
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            if (checkLine(i, 0, 0, 1, playerSymbol)) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
            if (checkLine(0, j, 1, 0, playerSymbol)) {
                return true;
            }
        }
        
        // Check main diagonals
        if (checkLine(0, 0, 1, 1, playerSymbol)) {
            return true;
        }
        if (checkLine(0, DEFAULT_BOARD_SIZE - 1, 1, -1, playerSymbol)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check if a line of the board contains five consecutive symbols.
     * 
     * @param startRow Starting row index
     * @param startCol Starting column index
     * @param deltaRow Row increment for each step
     * @param deltaCol Column increment for each step
     * @param playerSymbol The symbol to check for
     * @return true if five consecutive symbols are found, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        while (row >= 0 && row < DEFAULT_BOARD_SIZE && col >= 0 && col < DEFAULT_BOARD_SIZE) {
            if (board[row][col] == playerSymbol) {
                count++;
                if (count == 5) {
                    return true;
                }
            } else {
                count = 0;
            }
            
            row += deltaRow;
            col += deltaCol;
        }
        
        return false;
    }
    
    /**
     * Checks if the game board is full (no more moves possible).
     * 
     * @return true if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}