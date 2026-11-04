/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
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
     * Checks if a move is valid according to the game rules.
     * A move is valid if:
     * 1. The position is within the board boundaries
     * 2. The cell at the position is empty (contains 0)
     *
     * @param row The row index of the move
     * @param col The column index of the move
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
     * Checks if a player has won the game.
     * A player wins by getting five stones in a row horizontally, vertically, or diagonally.
     *
     * @param player The player ID (1 or 2) to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player) {
        // Check all possible winning patterns
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == player) {
                    // Check horizontal
                    if (checkDirection(player, i, j, 0, 1)) {
                        return true;
                    }
                    // Check vertical
                    if (checkDirection(player, i, j, 1, 0)) {
                        return true;
                    }
                    // Check diagonal (top-left to bottom-right)
                    if (checkDirection(player, i, j, 1, 1)) {
                        return true;
                    }
                    // Check diagonal (top-right to bottom-left)
                    if (checkDirection(player, i, j, 1, -1)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param player The player ID to check for
     * @param row Starting row index
     * @param col Starting column index
     * @param deltaRow Row increment for the direction
     * @param deltaCol Column increment for the direction
     * @return true if a winning sequence is found in this direction, false otherwise
     */
    private boolean checkDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row;
        int currentCol = col;
        
        // Count consecutive stones in positive direction
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == player) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        // Reset to starting position and count in negative direction
        currentRow = row - deltaRow;
        currentCol = col - deltaCol;
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == player) {
            count++;
            currentRow -= deltaRow;
            currentCol -= deltaCol;
        }
        
        // If we have 5 or more consecutive stones, we have a win
        return count >= 5;
    }
    
    /**
     * Places a stone on the board for the specified player at the given position.
     * This method assumes the move is already validated.
     *
     * @param player The player ID (1 or 2) placing the stone
     * @param row The row index where the stone is placed
     * @param col The column index where the stone is placed
     */
    public void placeStone(int player, int row, int col) {
        board[row][col] = player;
    }
    
    /**
     * Checks if the game board is full (no empty cells left).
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