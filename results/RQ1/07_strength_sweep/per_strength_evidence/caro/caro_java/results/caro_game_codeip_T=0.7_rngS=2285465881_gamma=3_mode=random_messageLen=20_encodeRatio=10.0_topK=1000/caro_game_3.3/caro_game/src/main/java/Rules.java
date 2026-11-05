/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates whether a move can be made at the specified position.
     *
     * @param row The row index of the position to validate.
     * @param col The column index of the position to validate.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the specified player has won the game.
     *
     * @param playerSymbol The symbol of the player to check for victory.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check all possible winning patterns: horizontal, vertical, diagonal
        return checkHorizontal(playerSymbol) || 
               checkVertical(playerSymbol) || 
               checkDiagonal(playerSymbol);
    }
    
    /**
     * Checks for a horizontal winning line for the specified player.
     *
     * @param playerSymbol The symbol of the player to check.
     * @return true if a horizontal winning line exists, false otherwise.
     */
    private boolean checkHorizontal(char playerSymbol) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] == playerSymbol &&
                    board[row][col+1] == playerSymbol &&
                    board[row][col+2] == playerSymbol &&
                    board[row][col+3] == playerSymbol &&
                    board[row][col+4] == playerSymbol) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Checks for a vertical winning line for the specified player.
     *
     * @param playerSymbol The symbol of the player to check.
     * @return true if a vertical winning line exists, false otherwise.
     */
    private boolean checkVertical(char playerSymbol) {
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row <= BOARD_SIZE - 5; row++) {
                if (board[row][col] == playerSymbol &&
                    board[row+1][col] == playerSymbol &&
                    board[row+2][col] == playerSymbol &&
                    board[row+3][col] == playerSymbol &&
                    board[row+4][col] == playerSymbol) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Checks for a diagonal winning line for the specified player.
     *
     * @param playerSymbol The symbol of the player to check.
     * @return true if a diagonal winning line exists, false otherwise.
     */
    private boolean checkDiagonal(char playerSymbol) {
        // Check for diagonals from top-left to bottom-right
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] == playerSymbol &&
                    board[row+1][col+1] == playerSymbol &&
                    board[row+2][col+2] == playerSymbol &&
                    board[row+3][col+3] == playerSymbol &&
                    board[row+4][col+4] == playerSymbol) {
                    return true;
                }
            }
        }
        
        // Check for diagonals from top-right to bottom-left
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (board[row][col] == playerSymbol &&
                    board[row+1][col-1] == playerSymbol &&
                    board[row+2][col-2] == playerSymbol &&
                    board[row+3][col-3] == playerSymbol &&
                    board[row+4][col-4] == playerSymbol) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     *
     * @param row The row index where the symbol should be placed.
     * @param col The column index where the symbol should be placed.
     * @param playerSymbol The symbol to place on the board.
     * @return true if the symbol was successfully placed, false otherwise.
     */
    public boolean placeSymbol(int row, int col, char playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }
}