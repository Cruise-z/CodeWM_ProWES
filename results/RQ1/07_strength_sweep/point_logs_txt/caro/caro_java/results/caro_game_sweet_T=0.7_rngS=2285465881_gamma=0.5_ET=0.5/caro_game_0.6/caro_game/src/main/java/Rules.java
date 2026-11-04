/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array of characters. */
    private char[][] board;
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /**
     * Constructor initializes the game board with empty spaces.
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
     * Checks if a move is valid according to the game rules.
     * 
     * @param row The row index where the move is attempted.
     * @param col The column index where the move is attempted.
     * @param symbol The symbol to be placed on the board.
     * @return True if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col, char symbol) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // Additional rule checks can be added here if needed
        // For now, we only check boundaries and occupancy
        
        return true;
    }
    
    /**
     * Places a symbol on the board at the specified position.
     * 
     * @param row The row index where the symbol is placed.
     * @param col The column index where the symbol is placed.
     * @param symbol The symbol to be placed on the board.
     * @return True if the symbol was successfully placed, false otherwise.
     */
    public boolean placeSymbol(int row, int col, char symbol) {
        if (isValidMove(row, col, symbol)) {
            board[row][col] = symbol;
            return true;
        }
        return false;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the player who made the last move.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char symbol) {
        // Check horizontal, vertical, and diagonal lines for a win
        return checkHorizontal(row, col, symbol) ||
               checkVertical(row, col, symbol) ||
               checkDiagonal(row, col, symbol);
    }
    
    /**
     * Helper method to check for a winning line horizontally.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the player who made the last move.
     * @return True if there's a horizontal win, false otherwise.
     */
    private boolean checkHorizontal(int row, int col, char symbol) {
        int count = 1; // Count includes the current position
        
        // Check leftward
        int c = col - 1;
        while (c >= 0 && board[row][c] == symbol) {
            count++;
            c--;
        }
        
        // Check rightward
        c = col + 1;
        while (c < BOARD_SIZE && board[row][c] == symbol) {
            count++;
            c++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for a winning line vertically.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the player who made the last move.
     * @return True if there's a vertical win, false otherwise.
     */
    private boolean checkVertical(int row, int col, char symbol) {
        int count = 1; // Count includes the current position
        
        // Check upward
        int r = row - 1;
        while (r >= 0 && board[r][col] == symbol) {
            count++;
            r--;
        }
        
        // Check downward
        r = row + 1;
        while (r < BOARD_SIZE && board[r][col] == symbol) {
            count++;
            r++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for a winning line diagonally.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the player who made the last move.
     * @return True if there's a diagonal win, false otherwise.
     */
    private boolean checkDiagonal(int row, int col, char symbol) {
        // Check main diagonal (top-left to bottom-right)
        int count = 1; // Count includes the current position
        
        // Check top-left
        int r = row - 1;
        int c = col - 1;
        while (r >= 0 && c >= 0 && board[r][c] == symbol) {
            count++;
            r--;
            c--;
        }
        
        // Check bottom-right
        r = row + 1;
        c = col + 1;
        while (r < BOARD_SIZE && c < BOARD_SIZE && board[r][c] == symbol) {
            count++;
            r++;
            c++;
        }
        
        if (count >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        count = 1; // Reset count
        
        // Check top-right
        r = row - 1;
        c = col + 1;
        while (r >= 0 && c < BOARD_SIZE && board[r][c] == symbol) {
            count++;
            r--;
            c++;
        }
        
        // Check bottom-left
        r = row + 1;
        c = col - 1;
        while (r < BOARD_SIZE && c >= 0 && board[r][c] == symbol) {
            count++;
            r++;
            c--;
        }
        
        return count >= 5;
    }
}