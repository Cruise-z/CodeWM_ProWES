/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board representation - 2D array to store game state. */
    private char[][] board;
    
    /** Current player symbol. */
    private char currentPlayer;
    
    /**
     * Constructor to initialize the game rules with a default board.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 'X';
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
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            if (checkLine(i, 0, 0, 1)) {
                return true;
            }
        }
        
        // Check vertical lines
        for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
            if (checkLine(0, j, 1, 0)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i < DEFAULT_BOARD_SIZE - 4; i++) {
            if (checkLine(i, 0, 1, 1)) {
                return true;
            }
        }
        for (int j = 0; j < DEFAULT_BOARD_SIZE - 4; j++) {
            if (checkLine(0, j, 1, 1)) {
                return true;
            }
        }
        
        // Check anti-diagonal lines (top-right to bottom-left)
        for (int i = 0; i < DEFAULT_BOARD_SIZE - 4; i++) {
            if (checkLine(i, DEFAULT_BOARD_SIZE - 1, 1, -1)) {
                return true;
            }
        }
        for (int j = 4; j < DEFAULT_BOARD_SIZE; j++) {
            if (checkLine(0, j, 1, -1)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there's a winning line starting at a given position.
     *
     * @param startRow the starting row index
     * @param startCol the starting column index
     * @param deltaRow the row increment per step
     * @param deltaCol the column increment per step
     * @return true if a winning line exists, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol) {
        char player = board[startRow][startCol];
        if (player == ' ') {
            return false;
        }
        
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            if (row < 0 || row >= DEFAULT_BOARD_SIZE || 
                col < 0 || col >= DEFAULT_BOARD_SIZE ||
                board[row][col] != player) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Places a move on the board for the current player.
     *
     * @param row the row index where the move should be placed
     * @param col the column index where the move should be placed
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        switchPlayer();
        return true;
    }
    
    /**
     * Switches the current player to the other player.
     */
    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
    
    /**
     * Gets the current player symbol.
     *
     * @return the current player symbol
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
}