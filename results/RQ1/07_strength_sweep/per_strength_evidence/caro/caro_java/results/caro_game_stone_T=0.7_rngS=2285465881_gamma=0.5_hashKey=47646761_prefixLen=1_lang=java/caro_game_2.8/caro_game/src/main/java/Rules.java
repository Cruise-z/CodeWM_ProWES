/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the Caro board (15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Constructor initializes the game board with empty cells.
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
     * Checks if a move is valid according to Caro game rules.
     * A move is valid if it's within the board boundaries and the cell is empty.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five stones in a row horizontally, vertically, or diagonally.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param player The player who made the last move (1 or 2)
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
     * @param player The player to check for (1 or 2)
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
        
        // If we have 5 or more stones in a line, player wins
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     * 
     * @param row The starting row index
     * @param col The starting column index
     * @param player The player to check for (1 or 2)
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @return The number of consecutive stones in the specified direction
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
     * 
     * @param row The row index where to place the stone
     * @param col The column index where to place the stone
     * @param player The player placing the stone (1 or 2)
     * @return true if the stone was placed successfully, false otherwise
     */
    public boolean placeStone(int row, int col, int player) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
            return true;
        }
        return false;
    }
    
    /**
     * Checks if the board is full (no empty cells left).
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