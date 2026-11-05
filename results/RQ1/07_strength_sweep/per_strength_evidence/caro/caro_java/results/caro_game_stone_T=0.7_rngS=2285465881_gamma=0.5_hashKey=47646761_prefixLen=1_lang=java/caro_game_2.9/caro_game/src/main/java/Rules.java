/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the Caro game board (default 15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Constructor initializes the game board.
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
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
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
     * Checks if a player has won the game.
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
     * Checks for a winning sequence in the horizontal direction.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player
     * @return true if there's a winning sequence horizontally, false otherwise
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
     * Checks for a winning sequence in the vertical direction.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player
     * @return true if there's a winning sequence vertically, false otherwise
     */
    private boolean checkVertical(int row, int col, char playerSymbol) {
        int count = 1; // Count includes the current position
        
        // Check upward
        int r = row - 1;
        while (r >= 0 && board[r][col] == playerSymbol) {
            count++;
            r--;
        }
        
        // Check downward
        r = row + 1;
        while (r < BOARD_SIZE && board[r][col] == playerSymbol) {
            count++;
            r++;
        }
        
        return count >= 5;
    }
    
    /**
     * Checks for a winning sequence in the diagonal direction.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player
     * @return true if there's a winning sequence diagonally, false otherwise
     */
    private boolean checkDiagonal(int row, int col, char playerSymbol) {
        // Check main diagonal (top-left to bottom-right)
        int count1 = 1; // Count includes the current position
        
        // Check upper-left
        int r = row - 1;
        int c = col - 1;
        while (r >= 0 && c >= 0 && board[r][c] == playerSymbol) {
            count1++;
            r--;
            c--;
        }
        
        // Check lower-right
        r = row + 1;
        c = col + 1;
        while (r < BOARD_SIZE && c < BOARD_SIZE && board[r][c] == playerSymbol) {
            count1++;
            r++;
            c++;
        }
        
        if (count1 >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        int count2 = 1; // Count includes the current position
        
        // Check upper-right
        r = row - 1;
        c = col + 1;
        while (r >= 0 && c < BOARD_SIZE && board[r][c] == playerSymbol) {
            count2++;
            r--;
            c++;
        }
        
        // Check lower-left
        r = row + 1;
        c = col - 1;
        while (r < BOARD_SIZE && c >= 0 && board[r][c] == playerSymbol) {
            count2++;
            r++;
            c--;
        }
        
        return count2 >= 5;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     * 
     * @param row The row index to place the symbol
     * @param col The column index to place the symbol
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the placement was successful, false otherwise
     */
    public boolean placeSymbol(int row, int col, char playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }
}