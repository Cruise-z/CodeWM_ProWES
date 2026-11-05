/**
 * Rules class defines the core rules of the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The size of the game board (15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array of integers. */
    private final int[][] board;
    
    /**
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     * A move is valid if it's within the board boundaries and the position is empty.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is empty (0 represents an empty cell)
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game after making a move.
     * A player wins by getting five stones in a row horizontally, vertically, or diagonally.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the move (1 for player1, 2 for player2).
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check all four directions: horizontal, vertical, diagonal up-left to down-right,
        // and diagonal up-right to down-left
        return checkDirection(row, col, player, 0, 1) || // Horizontal
               checkDirection(row, col, player, 1, 0) || // Vertical
               checkDirection(row, col, player, 1, 1) || // Diagonal down-right
               checkDirection(row, col, player, 1, -1);  // Diagonal down-left
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row The starting row index.
     * @param col The starting column index.
     * @param player The player to check for.
     * @param deltaRow The row increment for each step in the direction.
     * @param deltaCol The column increment for each step in the direction.
     * @return true if a winning sequence is found, false otherwise.
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current stone
        
        // Check in the positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        // If we have 5 or more stones in a row, the player wins
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param row The starting row index.
     * @param col The starting column index.
     * @param player The player to check for.
     * @param deltaRow The row increment for each step.
     * @param deltaCol The column increment for each step.
     * @return The number of consecutive stones in the specified direction.
     */
    private int countInDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
            if (board[r][c] == player) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
    
    /**
     * Places a stone on the board for the specified player at the given position.
     * This method assumes the move is already validated.
     *
     * @param row The row index where the stone is placed.
     * @param col The column index where the stone is placed.
     * @param player The player placing the stone (1 for player1, 2 for player2).
     */
    public void placeStone(int row, int col, int player) {
        board[row][col] = player;
    }
}