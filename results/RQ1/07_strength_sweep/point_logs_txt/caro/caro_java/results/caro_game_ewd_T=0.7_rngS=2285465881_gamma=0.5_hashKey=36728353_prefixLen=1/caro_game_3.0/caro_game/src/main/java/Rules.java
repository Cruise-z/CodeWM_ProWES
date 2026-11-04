/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the Caro board (default 15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is empty (contains 0)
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
        
        // Check if the position is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five consecutive stones in a row, column, or diagonal.
     *
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param player The player who made the last move (1 for Player 1, 2 for Player 2)
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check horizontal
        if (checkDirection(row, col, 0, 1, player)) {
            return true;
        }
        
        // Check vertical
        if (checkDirection(row, col, 1, 0, player)) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(row, col, 1, 1, player)) {
            return true;
        }
        
        // Check diagonal (top-right to bottom-left)
        if (checkDirection(row, col, 1, -1, player)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check for five consecutive stones in a given direction.
     *
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param player The player to check for
     * @return true if five consecutive stones of the player are found, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        int r = row + deltaRow;
        int c = col + deltaCol;
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE && board[r][c] == player) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }
        
        // Check in negative direction
        r = row - deltaRow;
        c = col - deltaCol;
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE && board[r][c] == player) {
            count++;
            r -= deltaRow;
            c -= deltaCol;
        }
        
        return count >= 5;
    }
    
    /**
     * Places a stone on the board for the specified player.
     *
     * @param row The row coordinate to place the stone
     * @param col The column coordinate to place the stone
     * @param player The player who places the stone (1 for Player 1, 2 for Player 2)
     */
    public void placeStone(int row, int col, int player) {
        board[row][col] = player;
    }
}