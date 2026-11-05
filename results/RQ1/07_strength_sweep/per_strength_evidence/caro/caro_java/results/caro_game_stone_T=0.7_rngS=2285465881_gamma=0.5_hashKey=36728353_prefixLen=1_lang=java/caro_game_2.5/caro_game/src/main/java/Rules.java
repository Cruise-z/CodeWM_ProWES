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
     * A player wins by getting five or more stones in a row (horizontally, vertically, or diagonally).
     *
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param player The player who made the last move (1 for Player 1, 2 for Player 2)
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check horizontal line
        if (checkDirection(row, col, 0, 1, player)) {
            return true;
        }
        
        // Check vertical line
        if (checkDirection(row, col, 1, 0, player)) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(row, col, 1, 1, player)) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        return checkDirection(row, col, 1, -1, player);
    }
    
    /**
     * Helper method to check if a player has formed a winning line in a specific direction.
     *
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param player The player to check for a win
     * @return true if the player has formed a winning line in the specified direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, player);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, player);
        
        // If we have 5 or more stones in a line, the player wins
        return count >= 5;
    }
    
    /**
     * Helper method to count stones in one direction from a starting point.
     *
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param player The player whose stones we're counting
     * @return Number of consecutive stones belonging to the player in the specified direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE) {
            
            if (board[currentRow][currentCol] == player) {
                count++;
                currentRow += deltaRow;
                currentCol += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
    
    /**
     * Places a stone on the board for the specified player at the given coordinates.
     * Assumes the move is already validated.
     *
     * @param row The row coordinate where the stone is placed
     * @param col The column coordinate where the stone is placed
     * @param player The player placing the stone (1 for Player 1, 2 for Player 2)
     */
    public void placeStone(int row, int col, int player) {
        board[row][col] = player;
    }
}