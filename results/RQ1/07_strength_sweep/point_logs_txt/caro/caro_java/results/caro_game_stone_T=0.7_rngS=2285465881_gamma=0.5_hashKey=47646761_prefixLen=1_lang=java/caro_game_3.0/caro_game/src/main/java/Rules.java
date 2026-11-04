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
     * @param player The player who made the last move ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char player) {
        // Check horizontal, vertical, and diagonal lines for a winning sequence
        return checkHorizontal(row, col, player) || 
               checkVertical(row, col, player) || 
               checkDiagonal(row, col, player);
    }
    
    /**
     * Helper method to check for a horizontal winning sequence.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param player The player who made the last move
     * @return true if there's a horizontal winning sequence, false otherwise
     */
    private boolean checkHorizontal(int row, int col, char player) {
        int count = 1; // Count the current piece
        
        // Check left
        for (int i = col - 1; i >= 0 && board[row][i] == player; i--) {
            count++;
        }
        
        // Check right
        for (int i = col + 1; i < BOARD_SIZE && board[row][i] == player; i++) {
            count++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for a vertical winning sequence.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param player The player who made the last move
     * @return true if there's a vertical winning sequence, false otherwise
     */
    private boolean checkVertical(int row, int col, char player) {
        int count = 1; // Count the current piece
        
        // Check up
        for (int i = row - 1; i >= 0 && board[i][col] == player; i--) {
            count++;
        }
        
        // Check down
        for (int i = row + 1; i < BOARD_SIZE && board[i][col] == player; i++) {
            count++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for a diagonal winning sequence.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param player The player who made the last move
     * @return true if there's a diagonal winning sequence, false otherwise
     */
    private boolean checkDiagonal(int row, int col, char player) {
        // Check main diagonal (top-left to bottom-right)
        int count = 1; // Count the current piece
        
        // Check top-left
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0 && board[i][j] == player; i--, j--) {
            count++;
        }
        
        // Check bottom-right
        for (int i = row + 1, j = col + 1; i < BOARD_SIZE && j < BOARD_SIZE && board[i][j] == player; i++, j++) {
            count++;
        }
        
        if (count >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        count = 1; // Count the current piece
        
        // Check top-right
        for (int i = row - 1, j = col + 1; i >= 0 && j < BOARD_SIZE && board[i][j] == player; i--, j++) {
            count++;
        }
        
        // Check bottom-left
        for (int i = row + 1, j = col - 1; i < BOARD_SIZE && j >= 0 && board[i][j] == player; i++, j--) {
            count++;
        }
        
        return count >= 5;
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     * 
     * @param row The row index where to place the mark
     * @param col The column index where to place the mark
     * @param player The player's mark ('X' or 'O')
     * @return true if the mark was placed successfully, false otherwise
     */
    public boolean placeMark(int row, int col, char player) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
            return true;
        }
        return false;
    }
}