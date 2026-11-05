/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 19;
    private final int[][] board;
    
    /** 
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with 0 (empty cells)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = 0;
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the game has been won by either player.
     * This is a simplified implementation focusing on horizontal wins.
     * A full implementation would check all directions (horizontal, vertical, diagonal).
     *
     * @return true if a win condition is met, false otherwise
     */
    public boolean checkWinCondition() {
        // Simplified win condition check for demonstration
        // In a complete implementation, this would check all possible winning lines
        
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row][col+1] &&
                    board[row][col] == board[row][col+2] &&
                    board[row][col] == board[row][col+3] &&
                    board[row][col] == board[row][col+4]) {
                    return true;
                }
            }
        }
        
        // Check vertical lines (commented out for simplicity in this example)
        /*
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row <= BOARD_SIZE - 5; row++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row+1][col] &&
                    board[row][col] == board[row+2][col] &&
                    board[row][col] == board[row+3][col] &&
                    board[row][col] == board[row+4][col]) {
                    return true;
                }
            }
        }
        */
        
        return false;
    }
    
    /**
     * Places a mark on the board for the specified player at the given position.
     * This method assumes the move has already been validated.
     *
     * @param playerNumber The player number (1 or 2) making the move
     * @param row The row coordinate where the mark is placed
     * @param col The column coordinate where the mark is placed
     */
    public void placeMark(int playerNumber, int row, int col) {
        board[row][col] = playerNumber;
    }
}