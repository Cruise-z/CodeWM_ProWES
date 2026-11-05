/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     *
     * @param row the row position to validate
     * @param col the column position to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the specified player has won the game.
     *
     * @param player the player to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player) {
        // Check all possible winning patterns on the board
        return checkRows(player) || checkColumns(player) || checkDiagonals(player);
    }
    
    /**
     * Places a move on the board for the specified player.
     *
     * @param row the row position for the move
     * @param col the column position for the move
     * @param player the player making the move
     */
    public void placeMove(int row, int col, int player) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
        }
    }
    
    /**
     * Checks for winning condition in rows.
     *
     * @param player the player to check
     * @return true if player has won in rows, false otherwise
     */
    private boolean checkRows(int player) {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] == player && 
                    board[row][col+1] == player && 
                    board[row][col+2] == player && 
                    board[row][col+3] == player && 
                    board[row][col+4] == player) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Checks for winning condition in columns.
     *
     * @param player the player to check
     * @return true if player has won in columns, false otherwise
     */
    private boolean checkColumns(int player) {
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row <= BOARD_SIZE - 5; row++) {
                if (board[row][col] == player && 
                    board[row+1][col] == player && 
                    board[row+2][col] == player && 
                    board[row+3][col] == player && 
                    board[row+4][col] == player) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Checks for winning condition in diagonals.
     *
     * @param player the player to check
     * @return true if player has won in diagonals, false otherwise
     */
    private boolean checkDiagonals(int player) {
        // Check main diagonals (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] == player && 
                    board[row+1][col+1] == player && 
                    board[row+2][col+2] == player && 
                    board[row+3][col+3] == player && 
                    board[row+4][col+4] == player) {
                    return true;
                }
            }
        }
        
        // Check anti-diagonals (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (board[row][col] == player && 
                    board[row+1][col-1] == player && 
                    board[row+2][col-2] == player && 
                    board[row+3][col-3] == player && 
                    board[row+4][col-4] == player) {
                    return true;
                }
            }
        }
        return false;
    }
}