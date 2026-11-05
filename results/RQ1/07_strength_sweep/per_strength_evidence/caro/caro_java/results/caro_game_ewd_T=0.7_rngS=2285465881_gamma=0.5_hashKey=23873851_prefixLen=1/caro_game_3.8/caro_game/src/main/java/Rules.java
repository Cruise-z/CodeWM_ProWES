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
        // Initialize board with empty cells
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
        return board[row][col] == ' ';
    }
    
    /**
     * Places a player's stone at the specified position on the board.
     *
     * @param row the row index where the stone should be placed
     * @param col the column index where the stone should be placed
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if the stone was successfully placed, false otherwise
     */
    public boolean placeStone(int row, int col, char playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five stones in a row horizontally, vertically, or diagonally.
     *
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check all possible winning patterns
        return checkHorizontal(playerSymbol) || 
               checkVertical(playerSymbol) || 
               checkDiagonal(playerSymbol);
    }
    
    /**
     * Helper method to check for horizontal winning patterns.
     *
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if a horizontal winning pattern exists, false otherwise
     */
    private boolean checkHorizontal(char playerSymbol) {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerSymbol && 
                    board[i][j+1] == playerSymbol && 
                    board[i][j+2] == playerSymbol && 
                    board[i][j+3] == playerSymbol && 
                    board[i][j+4] == playerSymbol) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for vertical winning patterns.
     *
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if a vertical winning pattern exists, false otherwise
     */
    private boolean checkVertical(char playerSymbol) {
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == playerSymbol && 
                    board[i+1][j] == playerSymbol && 
                    board[i+2][j] == playerSymbol && 
                    board[i+3][j] == playerSymbol && 
                    board[i+4][j] == playerSymbol) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for diagonal winning patterns.
     *
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if a diagonal winning pattern exists, false otherwise
     */
    private boolean checkDiagonal(char playerSymbol) {
        // Check diagonal from top-left to bottom-right
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerSymbol && 
                    board[i+1][j+1] == playerSymbol && 
                    board[i+2][j+2] == playerSymbol && 
                    board[i+3][j+3] == playerSymbol && 
                    board[i+4][j+4] == playerSymbol) {
                    return true;
                }
            }
        }
        
        // Check diagonal from top-right to bottom-left
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 4; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == playerSymbol && 
                    board[i+1][j-1] == playerSymbol && 
                    board[i+2][j-2] == playerSymbol && 
                    board[i+3][j-3] == playerSymbol && 
                    board[i+4][j-4] == playerSymbol) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Checks if the game board is full (no more moves can be made).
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