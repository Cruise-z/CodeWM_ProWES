/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with 0s (empty cells)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = 0;
            }
        }
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return True if the move is valid, false otherwise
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
     * Checks if the specified player has won the game.
     * 
     * @param playerNumber The player number (1 or 2) to check for win condition
     * @return True if the player has won, false otherwise
     */
    public boolean checkWinCondition(int playerNumber) {
        // Check all possible winning patterns (horizontal, vertical, diagonal)
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] == playerNumber) {
                    // Check horizontal
                    if (checkDirection(row, col, 0, 1, playerNumber)) {
                        return true;
                    }
                    // Check vertical
                    if (checkDirection(row, col, 1, 0, playerNumber)) {
                        return true;
                    }
                    // Check diagonal (top-left to bottom-right)
                    if (checkDirection(row, col, 1, 1, playerNumber)) {
                        return true;
                    }
                    // Check diagonal (top-right to bottom-left)
                    if (checkDirection(row, col, 1, -1, playerNumber)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check if a player has formed a line in a specific direction.
     * 
     * @param startRow Starting row position
     * @param startCol Starting column position
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param playerNumber The player number to check
     * @return True if a line of 5 consecutive cells is found, false otherwise
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, int playerNumber) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        // Count consecutive cells in the positive direction
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && 
               board[row][col] == playerNumber) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        // Reset to starting position and count in the negative direction
        row = startRow - deltaRow;
        col = startCol - deltaCol;
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && 
               board[row][col] == playerNumber) {
            count++;
            row -= deltaRow;
            col -= deltaCol;
        }
        
        // A win occurs when there are at least 5 consecutive cells
        return count >= 5;
    }
    
    /**
     * Places a move on the board for the specified player.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param playerNumber The player number (1 or 2) making the move
     * @return True if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int row, int col, int playerNumber) {
        if (isValidMove(row, col)) {
            board[row][col] = playerNumber;
            return true;
        }
        return false;
    }
    
    /**
     * Checks if the game is a draw (board is full with no winner).
     * 
     * @return True if the game is a draw, false otherwise
     */
    public boolean isDraw() {
        // Check if all cells are filled
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}