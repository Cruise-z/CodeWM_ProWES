/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board representing the current game state. */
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
     * Checks if a move is valid according to Caro game rules.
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
        
        // In a more complex implementation, additional validation could be added here
        // For now, we only check boundaries and occupied positions
        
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
        int count = 1; // Count the current piece
        
        // Check to the left
        for (int c = col - 1; c >= 0 && board[row][c] == playerSymbol; c--) {
            count++;
        }
        
        // Check to the right
        for (int c = col + 1; c < DEFAULT_BOARD_SIZE && board[row][c] == playerSymbol; c++) {
            count++;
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
        int count = 1; // Count the current piece
        
        // Check upwards
        for (int r = row - 1; r >= 0 && board[r][col] == playerSymbol; r--) {
            count++;
        }
        
        // Check downwards
        for (int r = row + 1; r < DEFAULT_BOARD_SIZE && board[r][col] == playerSymbol; r++) {
            count++;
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
        int count1 = 1; // Count the current piece
        
        // Check up-left
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0 && board[r][c] == playerSymbol; r--, c--) {
            count1++;
        }
        
        // Check down-right
        for (int r = row + 1, c = col + 1; r < DEFAULT_BOARD_SIZE && c < DEFAULT_BOARD_SIZE && board[r][c] == playerSymbol; r++, c++) {
            count1++;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        int count2 = 1; // Count the current piece
        
        // Check up-right
        for (int r = row - 1, c = col + 1; r >= 0 && c < DEFAULT_BOARD_SIZE && board[r][c] == playerSymbol; r--, c++) {
            count2++;
        }
        
        // Check down-left
        for (int r = row + 1, c = col - 1; r < DEFAULT_BOARD_SIZE && c >= 0 && board[r][c] == playerSymbol; r++, c--) {
            count2++;
        }
        
        return count1 >= 5 || count2 >= 5;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     * 
     * @param row The row index where the symbol should be placed
     * @param col The column index where the symbol should be placed
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     */
    public void placeSymbol(int row, int col, char playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
        }
    }
    
    /**
     * Gets the current state of the board at the specified position.
     * 
     * @param row The row index
     * @param col The column index
     * @return The character at the specified position (' ', 'X', or 'O')
     */
    public char getBoardState(int row, int col) {
        if (row >= 0 && row < DEFAULT_BOARD_SIZE && col >= 0 && col < DEFAULT_BOARD_SIZE) {
            return board[row][col];
        }
        return ' '; // Return space for invalid indices
    }
}