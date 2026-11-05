/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Constructor initializes the game board with default size.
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
     * Validates if a move is valid according to the game rules.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @param playerSymbol the symbol representing the player ('X' or 'O')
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
        
        // Additional validation could be added here for more complex rules
        // For now, we assume any empty cell is valid for placement
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting 5 of their symbols in a row horizontally, vertically, or diagonally.
     *
     * @return true if a player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            if (checkLineForWin(i, 0, 0, 1)) {
                return true;
            }
        }
        
        // Check vertical lines
        for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
            if (checkLineForWin(0, j, 1, 0)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            if (checkLineForWin(i, 0, 1, 1)) {
                return true;
            }
        }
        for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
            if (checkLineForWin(0, j, 1, 1)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            if (checkLineForWin(i, DEFAULT_BOARD_SIZE - 1, 1, -1)) {
                return true;
            }
        }
        for (int j = 4; j < DEFAULT_BOARD_SIZE; j++) {
            if (checkLineForWin(0, j, 1, -1)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if a line of five consecutive symbols exists starting at (startRow, startCol)
     * in the direction specified by (deltaRow, deltaCol).
     *
     * @param startRow the starting row index
     * @param startCol the starting column index
     * @param deltaRow the change in row for each step
     * @param deltaCol the change in column for each step
     * @return true if a winning line is found, false otherwise
     */
    private boolean checkLineForWin(int startRow, int startCol, int deltaRow, int deltaCol) {
        char lastSymbol = ' ';
        int count = 0;
        
        int currentRow = startRow;
        int currentCol = startCol;
        
        while (currentRow < DEFAULT_BOARD_SIZE && currentCol < DEFAULT_BOARD_SIZE && 
               currentRow >= 0 && currentCol >= 0) {
            
            char currentSymbol = board[currentRow][currentCol];
            
            if (currentSymbol != ' ') {
                if (currentSymbol == lastSymbol) {
                    count++;
                    if (count == 4) { // 5 in a row including the first
                        return true;
                    }
                } else {
                    lastSymbol = currentSymbol;
                    count = 0;
                }
            } else {
                lastSymbol = ' ';
                count = 0;
            }
            
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return false;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     * Assumes the move has already been validated.
     *
     * @param row the row index where to place the symbol
     * @param col the column index where to place the symbol
     * @param playerSymbol the symbol to place ('X' or 'O')
     */
    public void placeSymbol(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
    
    /**
     * Checks if the board is full (no more moves possible).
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