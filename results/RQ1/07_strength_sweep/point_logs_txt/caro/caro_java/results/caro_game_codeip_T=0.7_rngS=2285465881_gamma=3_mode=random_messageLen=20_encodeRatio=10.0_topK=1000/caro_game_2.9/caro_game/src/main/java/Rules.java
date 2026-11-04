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
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within board boundaries and the cell is empty.
     *
     * @param row The row index of the position to validate.
     * @param col The column index of the position to validate.
     * @return True if the move is valid, false otherwise.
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
     * Checks if the specified player has won the game.
     * A player wins by getting five or more of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @param playerSymbol The symbol representing the player to check for a win.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check all possible winning patterns
        return checkHorizontal(playerSymbol) || 
               checkVertical(playerSymbol) || 
               checkDiagonal(playerSymbol);
    }
    
    /**
     * Helper method to check for horizontal winning lines.
     *
     * @param playerSymbol The symbol representing the player to check.
     * @return True if there's a horizontal line of five or more symbols, false otherwise.
     */
    private boolean checkHorizontal(char playerSymbol) {
        for (int i = 0; i < BOARD_SIZE; i++) {
            int count = 0;
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == playerSymbol) {
                    count++;
                    if (count >= 5) {
                        return true;
                    }
                } else {
                    count = 0;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for vertical winning lines.
     *
     * @param playerSymbol The symbol representing the player to check.
     * @return True if there's a vertical line of five or more symbols, false otherwise.
     */
    private boolean checkVertical(char playerSymbol) {
        for (int j = 0; j < BOARD_SIZE; j++) {
            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (board[i][j] == playerSymbol) {
                    count++;
                    if (count >= 5) {
                        return true;
                    }
                } else {
                    count = 0;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for diagonal winning lines.
     *
     * @param playerSymbol The symbol representing the player to check.
     * @return True if there's a diagonal line of five or more symbols, false otherwise.
     */
    private boolean checkDiagonal(char playerSymbol) {
        // Check both diagonal directions
        return checkDiagonalDown(playerSymbol) || checkDiagonalUp(playerSymbol);
    }
    
    /**
     * Helper method to check for diagonal lines going down (top-left to bottom-right).
     *
     * @param playerSymbol The symbol representing the player to check.
     * @return True if there's a diagonal line of five or more symbols, false otherwise.
     */
    private boolean checkDiagonalDown(char playerSymbol) {
        for (int i = 0; i < BOARD_SIZE - 4; i++) {
            for (int j = 0; j < BOARD_SIZE - 4; j++) {
                int count = 0;
                for (int k = 0; k < 5; k++) {
                    if (board[i + k][j + k] == playerSymbol) {
                        count++;
                    } else {
                        break;
                    }
                }
                if (count == 5) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for diagonal lines going up (bottom-left to top-right).
     *
     * @param playerSymbol The symbol representing the player to check.
     * @return True if there's a diagonal line of five or more symbols, false otherwise.
     */
    private boolean checkDiagonalUp(char playerSymbol) {
        for (int i = 4; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE - 4; j++) {
                int count = 0;
                for (int k = 0; k < 5; k++) {
                    if (board[i - k][j + k] == playerSymbol) {
                        count++;
                    } else {
                        break;
                    }
                }
                if (count == 5) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Updates the game board with a player's move.
     * This method assumes the move is already validated.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @param playerSymbol The symbol representing the player making the move.
     */
    public void makeMove(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
}