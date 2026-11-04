/**
 * Rules class defines the core rules of the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The size of the game board (19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Checks if a move at the specified position is valid.
     * A move is valid if:
     * 1. The position is within the board boundaries
     * 2. The position is empty (no stone already placed)
     *
     * @param row The row index of the position to check
     * @param col The column index of the position to check
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if position is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game after placing a stone.
     * A player wins by getting five stones in a row (horizontally, vertically, or diagonally).
     *
     * @param row The row index of the last placed stone
     * @param col The column index of the last placed stone
     * @param player The player who placed the stone (1 or 2)
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check all four directions: horizontal, vertical, diagonal down-right, diagonal down-left
        return checkDirection(row, col, player, 0, 1) ||  // Horizontal
               checkDirection(row, col, player, 1, 0) ||  // Vertical
               checkDirection(row, col, player, 1, 1) ||  // Diagonal down-right
               checkDirection(row, col, player, 1, -1);   // Diagonal down-left
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row The starting row index
     * @param col The starting column index
     * @param player The player to check for
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current stone
        
        // Check in the positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param row The starting row index
     * @param col The starting column index
     * @param player The player to count
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @return the number of consecutive stones in the specified direction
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
     * Assumes the move is valid (checked before calling this method).
     *
     * @param row The row index to place the stone
     * @param col The column index to place the stone
     * @param player The player placing the stone (1 or 2)
     */
    public void placeStone(int row, int col, int player) {
        board[row][col] = player;
    }
    
    /**
     * Checks if the board is full (no empty positions left).
     *
     * @return true if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}