/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board used for game play. */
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
        // Check if row and column are within board boundaries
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
     * Checks if a player has won the game by getting five consecutive marks.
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
     * Helper method to check for five consecutive marks horizontally.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if five consecutive marks found horizontally, false otherwise
     */
    private boolean checkHorizontal(int row, int col, char playerSymbol) {
        int count = 1; // Count the current move
        
        // Check left side
        for (int i = col - 1; i >= 0 && board[row][i] == playerSymbol; i--) {
            count++;
        }
        
        // Check right side
        for (int i = col + 1; i < DEFAULT_BOARD_SIZE && board[row][i] == playerSymbol; i++) {
            count++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for five consecutive marks vertically.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if five consecutive marks found vertically, false otherwise
     */
    private boolean checkVertical(int row, int col, char playerSymbol) {
        int count = 1; // Count the current move
        
        // Check upward
        for (int i = row - 1; i >= 0 && board[i][col] == playerSymbol; i--) {
            count++;
        }
        
        // Check downward
        for (int i = row + 1; i < DEFAULT_BOARD_SIZE && board[i][col] == playerSymbol; i++) {
            count++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for five consecutive marks diagonally.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if five consecutive marks found diagonally, false otherwise
     */
    private boolean checkDiagonal(int row, int col, char playerSymbol) {
        // Check main diagonal (top-left to bottom-right)
        int count1 = 1; // Count the current move
        
        // Check top-left direction
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0 && board[i][j] == playerSymbol; i--, j--) {
            count1++;
        }
        
        // Check bottom-right direction
        for (int i = row + 1, j = col + 1; i < DEFAULT_BOARD_SIZE && j < DEFAULT_BOARD_SIZE && board[i][j] == playerSymbol; i++, j++) {
            count1++;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        int count2 = 1; // Count the current move
        
        // Check top-right direction
        for (int i = row - 1, j = col + 1; i >= 0 && j < DEFAULT_BOARD_SIZE && board[i][j] == playerSymbol; i--, j++) {
            count2++;
        }
        
        // Check bottom-left direction
        for (int i = row + 1, j = col - 1; i < DEFAULT_BOARD_SIZE && j >= 0 && board[i][j] == playerSymbol; i++, j--) {
            count2++;
        }
        
        return count1 >= 5 || count2 >= 5;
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
     * Gets the current state of the board.
     * 
     * @return The 2D character array representing the board
     */
    public char[][] getBoard() {
        return board;
    }
}