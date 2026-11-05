/**
 * Rules class defines the core rules of the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The size of the game board (n x n). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Default constructor for Rules.
     * Initializes an empty game board.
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
     * Checks if a move is valid according to the game rules.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if row and column are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if a player has won the game.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the last move ('X' or 'O').
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char player) {
        // Check horizontal, vertical, and diagonal lines
        return checkHorizontal(row, col, player) || 
               checkVertical(row, col, player) || 
               checkDiagonal(row, col, player);
    }
    
    /**
     * Helper method to check for a winning line horizontally.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the last move.
     * @return true if there's a winning horizontal line, false otherwise.
     */
    private boolean checkHorizontal(int row, int col, char player) {
        int count = 1; // Count the current piece
        
        // Check left side
        int c = col - 1;
        while (c >= 0 && board[row][c] == player) {
            count++;
            c--;
        }
        
        // Check right side
        c = col + 1;
        while (c < BOARD_SIZE && board[row][c] == player) {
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
     * @param player The player who made the last move.
     * @return true if there's a winning vertical line, false otherwise.
     */
    private boolean checkVertical(int row, int col, char player) {
        int count = 1; // Count the current piece
        
        // Check above
        int r = row - 1;
        while (r >= 0 && board[r][col] == player) {
            count++;
            r--;
        }
        
        // Check below
        r = row + 1;
        while (r < BOARD_SIZE && board[r][col] == player) {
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
     * @param player The player who made the last move.
     * @return true if there's a winning diagonal line, false otherwise.
     */
    private boolean checkDiagonal(int row, int col, char player) {
        // Check main diagonal (top-left to bottom-right)
        int count = 1; // Count the current piece
        
        // Check top-left direction
        int r = row - 1;
        int c = col - 1;
        while (r >= 0 && c >= 0 && board[r][c] == player) {
            count++;
            r--;
            c--;
        }
        
        // Check bottom-right direction
        r = row + 1;
        c = col + 1;
        while (r < BOARD_SIZE && c < BOARD_SIZE && board[r][c] == player) {
            count++;
            r++;
            c++;
        }
        
        if (count >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        count = 1; // Count the current piece
        
        // Check top-right direction
        r = row - 1;
        c = col + 1;
        while (r >= 0 && c < BOARD_SIZE && board[r][c] == player) {
            count++;
            r--;
            c++;
        }
        
        // Check bottom-left direction
        r = row + 1;
        c = col - 1;
        while (r < BOARD_SIZE && c >= 0 && board[r][c] == player) {
            count++;
            r++;
            c--;
        }
        
        return count >= 5;
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     * 
     * @param row The row index where the mark should be placed.
     * @param col The column index where the mark should be placed.
     * @param player The player whose mark is being placed.
     */
    public void placeMark(int row, int col, char player) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
        }
    }
    
    /**
     * Gets the current state of the board.
     * 
     * @return A 2D character array representing the current board state.
     */
    public char[][] getBoard() {
        return board;
    }
}