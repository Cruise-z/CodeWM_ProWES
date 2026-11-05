/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /** 
     * Default constructor for Rules.
     * Initializes an empty game board.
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
     * Validates if a move is allowed at the given position.
     * A move is valid if the position is within the board boundaries
     * and the cell is currently empty.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if cell is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if placing a piece at the given position results in a win condition.
     * A win occurs when five consecutive pieces of the same color appear horizontally,
     * vertically, or diagonally.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move results in a win, false otherwise
     */
    public boolean checkWinCondition(int row, int col) {
        // For this implementation, we assume the move was made by the current player
        // and check if it forms a winning line
        
        // Get the player who made the move (1 for Player 1, 2 for Player 2)
        int player = board[row][col];
        
        // Check all four directions: horizontal, vertical, diagonal up-right, diagonal down-right
        return checkDirection(row, col, 0, 1, player) ||   // Horizontal
               checkDirection(row, col, 1, 0, player) ||   // Vertical
               checkDirection(row, col, 1, 1, player) ||   // Diagonal down-right
               checkDirection(row, col, 1, -1, player);    // Diagonal down-left
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param deltaRow Row increment for direction
     * @param deltaCol Column increment for direction
     * @param player The player to check for
     * @return true if a winning line exists in this direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current piece
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, player);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, player);
        
        // Win condition: 5 consecutive pieces
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in a direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param deltaRow Row increment for direction
     * @param deltaCol Column increment for direction
     * @param player The player to check for
     * @return Number of consecutive pieces in this direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        // Continue counting while we're within board boundaries and find matching pieces
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == player) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
}