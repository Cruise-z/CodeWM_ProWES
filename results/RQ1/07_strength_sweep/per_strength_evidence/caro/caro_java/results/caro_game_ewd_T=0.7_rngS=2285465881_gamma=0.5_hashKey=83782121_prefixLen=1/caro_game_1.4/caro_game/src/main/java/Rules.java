/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final String[][] board;
    
    /**
     * Constructor initializes the game board.
     */
    public Rules() {
        this.board = new String[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty cells
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = "";
            }
        }
    }

    /**
     * Validates if a move is valid according to the game rules.
     *
     * @param row The row index where the move is to be placed.
     * @param col The column index where the move is to be placed.
     * @param playerSymbol The symbol representing the player making the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col, String playerSymbol) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (!board[row][col].isEmpty()) {
            return false;
        }
        
        // Additional rule validations can be added here
        
        return true;
    }

    /**
     * Checks if the specified player has won the game.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerSymbol The symbol representing the player who made the last move.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, String playerSymbol) {
        // Check horizontal, vertical, and diagonal lines for a win
        return checkHorizontal(row, col, playerSymbol) ||
               checkVertical(row, col, playerSymbol) ||
               checkDiagonal(row, col, playerSymbol);
    }
    
    /**
     * Helper method to check for a horizontal win.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerSymbol The symbol representing the player.
     * @return true if there's a horizontal win, false otherwise.
     */
    private boolean checkHorizontal(int row, int col, String playerSymbol) {
        int count = 1; // Count includes the current position
        
        // Check left side
        int c = col - 1;
        while (c >= 0 && board[row][c].equals(playerSymbol)) {
            count++;
            c--;
        }
        
        // Check right side
        c = col + 1;
        while (c < BOARD_SIZE && board[row][c].equals(playerSymbol)) {
            count++;
            c++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for a vertical win.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerSymbol The symbol representing the player.
     * @return true if there's a vertical win, false otherwise.
     */
    private boolean checkVertical(int row, int col, String playerSymbol) {
        int count = 1; // Count includes the current position
        
        // Check upward
        int r = row - 1;
        while (r >= 0 && board[r][col].equals(playerSymbol)) {
            count++;
            r--;
        }
        
        // Check downward
        r = row + 1;
        while (r < BOARD_SIZE && board[r][col].equals(playerSymbol)) {
            count++;
            r++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for a diagonal win.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerSymbol The symbol representing the player.
     * @return true if there's a diagonal win, false otherwise.
     */
    private boolean checkDiagonal(int row, int col, String playerSymbol) {
        // Check main diagonal (top-left to bottom-right)
        int count1 = 1; // Count includes the current position
        
        // Check top-left direction
        int r = row - 1;
        int c = col - 1;
        while (r >= 0 && c >= 0 && board[r][c].equals(playerSymbol)) {
            count1++;
            r--;
            c--;
        }
        
        // Check bottom-right direction
        r = row + 1;
        c = col + 1;
        while (r < BOARD_SIZE && c < BOARD_SIZE && board[r][c].equals(playerSymbol)) {
            count1++;
            r++;
            c++;
        }
        
        if (count1 >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        int count2 = 1; // Count includes the current position
        
        // Check top-right direction
        r = row - 1;
        c = col + 1;
        while (r >= 0 && c < BOARD_SIZE && board[r][c].equals(playerSymbol)) {
            count2++;
            r--;
            c++;
        }
        
        // Check bottom-left direction
        r = row + 1;
        c = col - 1;
        while (r < BOARD_SIZE && c >= 0 && board[r][c].equals(playerSymbol)) {
            count2++;
            r++;
            c--;
        }
        
        return count2 >= 5;
    }
    
    /**
     * Places a move on the board.
     *
     * @param row The row index where the move is to be placed.
     * @param col The column index where the move is to be placed.
     * @param playerSymbol The symbol representing the player making the move.
     */
    public void placeMove(int row, int col, String playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
        }
    }
    
    /**
     * Gets the current state of the board at a specific position.
     *
     * @param row The row index.
     * @param col The column index.
     * @return The symbol at the specified position, or empty string if unoccupied.
     */
    public String getCell(int row, int col) {
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return "";
        }
        return board[row][col];
    }
}