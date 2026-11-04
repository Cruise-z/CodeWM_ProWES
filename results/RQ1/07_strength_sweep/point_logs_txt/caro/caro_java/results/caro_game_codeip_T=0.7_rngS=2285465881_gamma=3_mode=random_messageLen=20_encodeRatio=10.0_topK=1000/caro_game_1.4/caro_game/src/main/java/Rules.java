/**
 * Rules class encapsulates the game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The game board size - default is 19x19 */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array */
    private final int[][] board;
    
    /** 
     * Constructor initializes the game board with empty cells.
     * Empty cells are represented by 0, Player 1 by 1, and Player 2 by 2.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * A move is valid if it's within the board boundaries and the cell is empty.
     *
     * @param move An array containing the row and column coordinates [row, column]
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int[] move) {
        // Check if move is null
        if (move == null || move.length < 2) {
            return false;
        }
        
        int row = move[0];
        int col = move[1];
        
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the most recent move results in a win condition.
     * A win occurs when a player has 5 or more consecutive stones in a row,
     * column, or diagonal.
     *
     * @param move An array containing the row and column coordinates [row, column]
     * @return true if the move results in a win, false otherwise
     */
    public boolean checkWinCondition(int[] move) {
        // Check if move is null
        if (move == null || move.length < 2) {
            return false;
        }
        
        int row = move[0];
        int col = move[1];
        
        // Get the player who made the move (1 for player1, 2 for player2)
        int player = board[row][col];
        
        // If no player placed a stone at this position, return false
        if (player == 0) {
            return false;
        }
        
        // Check all four directions: horizontal, vertical, diagonal (top-left to bottom-right),
        // and diagonal (top-right to bottom-left)
        return checkDirection(row, col, 0, 1, player) ||   // Horizontal
               checkDirection(row, col, 1, 0, player) ||   // Vertical
               checkDirection(row, col, 1, 1, player) ||   // Diagonal \
               checkDirection(row, col, 1, -1, player);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     *
     * @param row Starting row position
     * @param col Starting column position
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param player The player to check for consecutive stones
     * @return true if 5 or more consecutive stones of the same player are found
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, player);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, player);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param row Starting row position
     * @param col Starting column position
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param player The player to check for consecutive stones
     * @return Number of consecutive stones of the same player in this direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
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