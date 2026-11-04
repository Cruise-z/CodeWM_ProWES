/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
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
     * Checks if a move is valid according to Caro game rules.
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
        
        // Check if the cell is already occupied
        if (!board[row][col].isEmpty()) {
            return false;
        }
        
        // If all checks pass, the move is valid
        return true;
    }
    
    /**
     * Checks if a player has won the game.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param player The player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, String player) {
        // Check horizontal, vertical, and diagonal lines for five consecutive stones
        return checkHorizontal(row, col, player) || 
               checkVertical(row, col, player) || 
               checkDiagonal(row, col, player);
    }
    
    /**
     * Helper method to check for five consecutive stones horizontally.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param player The player who made the last move
     * @return true if there are five consecutive stones horizontally, false otherwise
     */
    private boolean checkHorizontal(int row, int col, String player) {
        int count = 1; // Count the current stone
        
        // Check left
        int c = col - 1;
        while (c >= 0 && board[row][c].equals(player)) {
            count++;
            c--;
        }
        
        // Check right
        c = col + 1;
        while (c < BOARD_SIZE && board[row][c].equals(player)) {
            count++;
            c++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for five consecutive stones vertically.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param player The player who made the last move
     * @return true if there are five consecutive stones vertically, false otherwise
     */
    private boolean checkVertical(int row, int col, String player) {
        int count = 1; // Count the current stone
        
        // Check up
        int r = row - 1;
        while (r >= 0 && board[r][col].equals(player)) {
            count++;
            r--;
        }
        
        // Check down
        r = row + 1;
        while (r < BOARD_SIZE && board[r][col].equals(player)) {
            count++;
            r++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for five consecutive stones diagonally.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param player The player who made the last move
     * @return true if there are five consecutive stones diagonally, false otherwise
     */
    private boolean checkDiagonal(int row, int col, String player) {
        // Check main diagonal (top-left to bottom-right)
        int count = 1; // Count the current stone
        
        // Check up-left
        int r = row - 1;
        int c = col - 1;
        while (r >= 0 && c >= 0 && board[r][c].equals(player)) {
            count++;
            r--;
            c--;
        }
        
        // Check down-right
        r = row + 1;
        c = col + 1;
        while (r < BOARD_SIZE && c < BOARD_SIZE && board[r][c].equals(player)) {
            count++;
            r++;
            c++;
        }
        
        if (count >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        count = 1; // Count the current stone
        
        // Check up-right
        r = row - 1;
        c = col + 1;
        while (r >= 0 && c < BOARD_SIZE && board[r][c].equals(player)) {
            count++;
            r--;
            c++;
        }
        
        // Check down-left
        r = row + 1;
        c = col - 1;
        while (r < BOARD_SIZE && c >= 0 && board[r][c].equals(player)) {
            count++;
            r++;
            c--;
        }
        
        return count >= 5;
    }
    
    /**
     * Places a stone on the board at the specified position.
     * 
     * @param row The row index where the stone should be placed
     * @param col The column index where the stone should be placed
     * @param player The player who places the stone
     * @return true if the stone was successfully placed, false otherwise
     */
    public boolean placeStone(int row, int col, String player) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
            return true;
        }
        return false;
    }
    
    /**
     * Gets the current state of the board.
     * 
     * @return A 2D array representing the current board state
     */
    public String[][] getBoard() {
        return board;
    }
}