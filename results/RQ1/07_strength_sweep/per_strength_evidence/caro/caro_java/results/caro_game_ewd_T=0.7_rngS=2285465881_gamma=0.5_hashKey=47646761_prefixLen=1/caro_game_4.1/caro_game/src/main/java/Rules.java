/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array */
    private final char[][] board;
    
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
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, char playerSymbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // In a more complex implementation, additional validation could be added here
        // For now, we just check boundaries and occupied positions
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check horizontal, vertical, and diagonal lines for a winning sequence
        return checkHorizontal(row, col, playerSymbol) ||
               checkVertical(row, col, playerSymbol) ||
               checkDiagonal(row, col, playerSymbol);
    }
    
    /**
     * Helper method to check for a winning sequence horizontally.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if there's a horizontal winning sequence, false otherwise
     */
    private boolean checkHorizontal(int row, int col, char playerSymbol) {
        int count = 1; // Count includes the current position
        
        // Check left side
        int c = col - 1;
        while (c >= 0 && board[row][c] == playerSymbol) {
            count++;
            c--;
        }
        
        // Check right side
        c = col + 1;
        while (c < BOARD_SIZE && board[row][c] == playerSymbol) {
            count++;
            c++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for a winning sequence vertically.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if there's a vertical winning sequence, false otherwise
     */
    private boolean checkVertical(int row, int col, char playerSymbol) {
        int count = 1; // Count includes the current position
        
        // Check above
        int r = row - 1;
        while (r >= 0 && board[r][col] == playerSymbol) {
            count++;
            r--;
        }
        
        // Check below
        r = row + 1;
        while (r < BOARD_SIZE && board[r][col] == playerSymbol) {
            count++;
            r++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for a winning sequence diagonally.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if there's a diagonal winning sequence, false otherwise
     */
    private boolean checkDiagonal(int row, int col, char playerSymbol) {
        // Check main diagonal (top-left to bottom-right)
        int count = 1; // Count includes the current position
        
        // Check top-left direction
        int r = row - 1;
        int c = col - 1;
        while (r >= 0 && c >= 0 && board[r][c] == playerSymbol) {
            count++;
            r--;
            c--;
        }
        
        // Check bottom-right direction
        r = row + 1;
        c = col + 1;
        while (r < BOARD_SIZE && c < BOARD_SIZE && board[r][c] == playerSymbol) {
            count++;
            r++;
            c++;
        }
        
        if (count >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        count = 1; // Reset count for new direction
        
        // Check top-right direction
        r = row - 1;
        c = col + 1;
        while (r >= 0 && c < BOARD_SIZE && board[r][c] == playerSymbol) {
            count++;
            r--;
            c++;
        }
        
        // Check bottom-left direction
        r = row + 1;
        c = col - 1;
        while (r < BOARD_SIZE && c >= 0 && board[r][c] == playerSymbol) {
            count++;
            r++;
            c--;
        }
        
        return count >= 5;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     */
    public void makeMove(int row, int col, char playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
        }
    }
    
    /**
     * Gets the current state of the board.
     * 
     * @return The 2D character array representing the board
     */
    public char[][] getBoard() {
        return board;
    }
}