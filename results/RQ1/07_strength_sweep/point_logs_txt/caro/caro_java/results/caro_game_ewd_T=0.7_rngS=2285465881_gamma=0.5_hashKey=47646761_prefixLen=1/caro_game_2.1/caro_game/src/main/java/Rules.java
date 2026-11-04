/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board used for game state tracking. */
    private final char[][] board;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty spaces.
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
     * @param row The row index of the move
     * @param col The column index of the move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, char playerSymbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // Check if player symbol is valid
        if (playerSymbol != 'X' && playerSymbol != 'O') {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if a player has won the game.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check horizontal, vertical, and diagonal lines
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
     * @return true if there's a horizontal win, false otherwise
     */
    private boolean checkHorizontal(int row, int col, char playerSymbol) {
        int count = 1; // Count the current piece
        
        // Check left side
        int c = col - 1;
        while (c >= 0 && board[row][c] == playerSymbol) {
            count++;
            c--;
        }
        
        // Check right side
        c = col + 1;
        while (c < DEFAULT_BOARD_SIZE && board[row][c] == playerSymbol) {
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
     * @return true if there's a vertical win, false otherwise
     */
    private boolean checkVertical(int row, int col, char playerSymbol) {
        int count = 1; // Count the current piece
        
        // Check above
        int r = row - 1;
        while (r >= 0 && board[r][col] == playerSymbol) {
            count++;
            r--;
        }
        
        // Check below
        r = row + 1;
        while (r < DEFAULT_BOARD_SIZE && board[r][col] == playerSymbol) {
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
     * @return true if there's a diagonal win, false otherwise
     */
    private boolean checkDiagonal(int row, int col, char playerSymbol) {
        // Check main diagonal (top-left to bottom-right)
        int count = 1; // Count the current piece
        
        // Check top-left
        int r = row - 1;
        int c = col - 1;
        while (r >= 0 && c >= 0 && board[r][c] == playerSymbol) {
            count++;
            r--;
            c--;
        }
        
        // Check bottom-right
        r = row + 1;
        c = col + 1;
        while (r < DEFAULT_BOARD_SIZE && c < DEFAULT_BOARD_SIZE && board[r][c] == playerSymbol) {
            count++;
            r++;
            c++;
        }
        
        if (count >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        count = 1; // Count the current piece
        
        // Check top-right
        r = row - 1;
        c = col + 1;
        while (r >= 0 && c < DEFAULT_BOARD_SIZE && board[r][c] == playerSymbol) {
            count++;
            r--;
            c++;
        }
        
        // Check bottom-left
        r = row + 1;
        c = col - 1;
        while (r < DEFAULT_BOARD_SIZE && c >= 0 && board[r][c] == playerSymbol) {
            count++;
            r++;
            c--;
        }
        
        return count >= 5;
    }
    
    /**
     * Updates the board with a player's move.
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