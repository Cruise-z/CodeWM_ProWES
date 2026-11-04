/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles move validation and win condition checking.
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
     * @param row the row index where the move is to be made
     * @param col the column index where the move is to be made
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
        
        // Check if the player symbol is valid
        if (playerSymbol != 'X' && playerSymbol != 'O') {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if a player has won the game based on the current board state.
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
        for (int i = 0; i < DEFAULT_BOARD_SIZE - 4; i++) {
            if (checkLineForWin(i, 0, 1, 1)) {
                return true;
            }
        }
        for (int j = 0; j < DEFAULT_BOARD_SIZE - 4; j++) {
            if (checkLineForWin(0, j, 1, 1)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i < DEFAULT_BOARD_SIZE - 4; i++) {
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
     * Helper method to check if there's a winning sequence along a specified direction.
     *
     * @param startRow starting row index
     * @param startCol starting column index
     * @param deltaRow row increment for each step
     * @param deltaCol column increment for each step
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkLineForWin(int startRow, int startCol, int deltaRow, int deltaCol) {
        char lastSymbol = ' ';
        int count = 0;
        
        int row = startRow;
        int col = startCol;
        
        while (row >= 0 && row < DEFAULT_BOARD_SIZE && 
               col >= 0 && col < DEFAULT_BOARD_SIZE) {
            
            char currentSymbol = board[row][col];
            
            if (currentSymbol == lastSymbol && currentSymbol != ' ') {
                count++;
                if (count == 4) { // 5 in a row wins
                    return true;
                }
            } else {
                lastSymbol = currentSymbol;
                count = 0;
            }
            
            row += deltaRow;
            col += deltaCol;
        }
        
        return false;
    }
    
    /**
     * Places a move on the board.
     *
     * @param row the row index where the move is made
     * @param col the column index where the move is made
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     */
    public void placeMove(int row, int col, char playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
        }
    }
}