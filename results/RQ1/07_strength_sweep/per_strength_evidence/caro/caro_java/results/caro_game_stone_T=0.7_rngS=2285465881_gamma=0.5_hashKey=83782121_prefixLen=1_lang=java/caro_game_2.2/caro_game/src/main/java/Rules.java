/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** Current player's symbol. */
    private char currentPlayerSymbol;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayerSymbol = 'X';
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
     * @param row The row index where the move is to be placed.
     * @param col The column index where the move is to be placed.
     * @return true if the move is valid, false otherwise.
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
     * Places a move on the board.
     *
     * @param row The row index where the move is to be placed.
     * @param col The column index where the move is to be placed.
     * @return true if the move was successfully placed, false otherwise.
     */
    public boolean placeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayerSymbol;
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @return true if the current player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col) {
        char symbol = board[row][col];
        
        // Check horizontal
        if (checkDirection(symbol, row, col, 0, 1) || 
            checkDirection(symbol, row, col, 0, -1)) {
            return true;
        }
        
        // Check vertical
        if (checkDirection(symbol, row, col, 1, 0) || 
            checkDirection(symbol, row, col, -1, 0)) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(symbol, row, col, 1, 1) || 
            checkDirection(symbol, row, col, -1, -1)) {
            return true;
        }
        
        // Check diagonal (top-right to bottom-left)
        if (checkDirection(symbol, row, col, 1, -1) || 
            checkDirection(symbol, row, col, -1, 1)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check consecutive symbols in a specific direction.
     *
     * @param symbol The symbol to check for.
     * @param row The starting row position.
     * @param col The starting column position.
     * @param deltaRow The row increment for the direction.
     * @param deltaCol The column increment for the direction.
     * @return true if five consecutive symbols are found in the specified direction, false otherwise.
     */
    private boolean checkDirection(char symbol, int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the original position
        
        // Check in positive direction
        int r = row + deltaRow;
        int c = col + deltaCol;
        while (r >= 0 && r < DEFAULT_BOARD_SIZE && c >= 0 && c < DEFAULT_BOARD_SIZE && 
               board[r][c] == symbol) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }
        
        // Check in negative direction
        r = row - deltaRow;
        c = col - deltaCol;
        while (r >= 0 && r < DEFAULT_BOARD_SIZE && c >= 0 && c < DEFAULT_BOARD_SIZE && 
               board[r][c] == symbol) {
            count++;
            r -= deltaRow;
            c -= deltaCol;
        }
        
        return count >= 5;
    }
    
    /**
     * Switches the current player's turn.
     */
    public void switchPlayer() {
        currentPlayerSymbol = (currentPlayerSymbol == 'X') ? 'O' : 'X';
    }
    
    /**
     * Gets the current player's symbol.
     *
     * @return The current player's symbol.
     */
    public char getCurrentPlayerSymbol() {
        return currentPlayerSymbol;
    }
}