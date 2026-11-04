/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and win conditions.
 */
public class Rules {
    
    /** The size of the game board (n x n). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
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
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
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
        // Check horizontal, vertical, and diagonal lines for a win
        return checkHorizontal(row, col, player) ||
               checkVertical(row, col, player) ||
               checkDiagonal(row, col, player);
    }
    
    /**
     * Helper method to check for a winning sequence horizontally.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the last move.
     * @return true if there's a horizontal win, false otherwise.
     */
    private boolean checkHorizontal(int row, int col, char player) {
        int count = 1; // Count the last move
        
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
     * Helper method to check for a winning sequence vertically.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the last move.
     * @return true if there's a vertical win, false otherwise.
     */
    private boolean checkVertical(int row, int col, char player) {
        int count = 1; // Count the last move
        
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
     * Helper method to check for a winning sequence diagonally.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the last move.
     * @return true if there's a diagonal win, false otherwise.
     */
    private boolean checkDiagonal(int row, int col, char player) {
        // Check main diagonal (top-left to bottom-right)
        int count1 = 1; // Count the last move
        
        // Check upper-left
        int r = row - 1;
        int c = col - 1;
        while (r >= 0 && c >= 0 && board[r][c] == player) {
            count1++;
            r--;
            c--;
        }
        
        // Check lower-right
        r = row + 1;
        c = col + 1;
        while (r < BOARD_SIZE && c < BOARD_SIZE && board[r][c] == player) {
            count1++;
            r++;
            c++;
        }
        
        if (count1 >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        int count2 = 1; // Count the last move
        
        // Check upper-right
        r = row - 1;
        c = col + 1;
        while (r >= 0 && c < BOARD_SIZE && board[r][c] == player) {
            count2++;
            r--;
            c++;
        }
        
        // Check lower-left
        r = row + 1;
        c = col - 1;
        while (r < BOARD_SIZE && c >= 0 && board[r][c] == player) {
            count2++;
            r++;
            c--;
        }
        
        return count2 >= 5;
    }
    
    /**
     * Updates the game board with a player's move.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @param player The player who made the move ('X' or 'O').
     * @return true if the move was successfully placed, false otherwise.
     */
    public boolean makeMove(int row, int col, char player) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = player;
        return true;
    }
    
    /**
     * Gets the current state of the game board.
     * 
     * @return A 2D character array representing the board state.
     */
    public char[][] getBoard() {
        return board;
    }
}