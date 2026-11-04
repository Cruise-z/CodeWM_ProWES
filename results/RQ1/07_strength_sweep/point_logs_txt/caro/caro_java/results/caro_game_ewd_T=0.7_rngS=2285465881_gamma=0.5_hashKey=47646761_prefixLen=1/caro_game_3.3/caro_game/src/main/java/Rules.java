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
     * @param row Row index of the move
     * @param col Column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if a player has won the game after placing a stone.
     * 
     * @param row Row index of the last placed stone
     * @param col Column index of the last placed stone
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
     * @param row Row index of the last placed stone
     * @param col Column index of the last placed stone
     * @param playerSymbol The symbol representing the player
     * @return true if there's a horizontal winning sequence, false otherwise
     */
    private boolean checkHorizontal(int row, int col, char playerSymbol) {
        int count = 1; // Count the current stone
        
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
     * @param row Row index of the last placed stone
     * @param col Column index of the last placed stone
     * @param playerSymbol The symbol representing the player
     * @return true if there's a vertical winning sequence, false otherwise
     */
    private boolean checkVertical(int row, int col, char playerSymbol) {
        int count = 1; // Count the current stone
        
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
     * @param row Row index of the last placed stone
     * @param col Column index of the last placed stone
     * @param playerSymbol The symbol representing the player
     * @return true if there's a diagonal winning sequence, false otherwise
     */
    private boolean checkDiagonal(int row, int col, char playerSymbol) {
        // Check main diagonal (top-left to bottom-right)
        int count1 = 1; // Count the current stone
        int r = row - 1;
        int c = col - 1;
        while (r >= 0 && c >= 0 && board[r][c] == playerSymbol) {
            count1++;
            r--;
            c--;
        }
        
        r = row + 1;
        c = col + 1;
        while (r < DEFAULT_BOARD_SIZE && c < DEFAULT_BOARD_SIZE && board[r][c] == playerSymbol) {
            count1++;
            r++;
            c++;
        }
        
        if (count1 >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        int count2 = 1; // Count the current stone
        r = row - 1;
        c = col + 1;
        while (r >= 0 && c < DEFAULT_BOARD_SIZE && board[r][c] == playerSymbol) {
            count2++;
            r--;
            c++;
        }
        
        r = row + 1;
        c = col - 1;
        while (r < DEFAULT_BOARD_SIZE && c >= 0 && board[r][c] == playerSymbol) {
            count2++;
            r++;
            c--;
        }
        
        return count2 >= 5;
    }
    
    /**
     * Places a stone on the board at the specified position.
     * 
     * @param row Row index to place the stone
     * @param col Column index to place the stone
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the stone was placed successfully, false otherwise
     */
    public boolean placeStone(int row, int col, char playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }
}