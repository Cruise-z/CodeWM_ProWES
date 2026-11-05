/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final char[][] board;
    
    /**
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return True if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param playerSymbol The symbol of the player ('X' or 'O').
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check horizontal lines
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
        
        // Check vertical lines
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
        
        // Check diagonal (top-left to bottom-right)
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
        
        // Check diagonal (top-right to bottom-left)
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
     * @param row The row index where the symbol will be placed.
     * @param col The column index where the symbol will be placed.
     * @param playerSymbol The symbol of the player making the move.
     * @return True if the symbol was successfully placed, false otherwise.
     */
    public boolean placeSymbol(int row, int col, char playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }
}