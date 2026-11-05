/**
 * Rules class defines the core rules of the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The size of the game board (15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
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
        // Check if the move is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five consecutive stones in a row, column, or diagonal.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the last move (1 or 2).
     * @return true if the player has won, false otherwise.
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
        if (checkDirection(row, col, 1, -1, player)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     *
     * @param row The starting row index.
     * @param col The starting column index.
     * @param deltaRow The row increment for each step.
     * @param deltaCol The column increment for each step.
     * @param player The player to check for.
     * @return true if a winning line is found, false otherwise.
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the last move
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, player);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, player);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param row The starting row index.
     * @param col The starting column index.
     * @param deltaRow The row increment for each step.
     * @param deltaCol The column increment for each step.
     * @param player The player to check for.
     * @return The number of consecutive stones found in the specified direction.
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
     * Places a stone on the board for the specified player at the given position.
     *
     * @param row The row index where the stone should be placed.
     * @param col The column index where the stone should be placed.
     * @param player The player placing the stone (1 or 2).
     * @return true if the stone was successfully placed, false otherwise.
     */
    public boolean placeStone(int row, int col, int player) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = player;
        return true;
    }
}