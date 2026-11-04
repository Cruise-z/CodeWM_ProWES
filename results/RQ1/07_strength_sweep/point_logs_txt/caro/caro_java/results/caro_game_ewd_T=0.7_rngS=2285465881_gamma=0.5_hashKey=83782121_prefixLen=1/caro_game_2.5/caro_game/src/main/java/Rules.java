/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board size (15x15 grid). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array of integers. 
     * 0 means empty, 1 means player1's stone, 2 means player2's stone. */
    private final int[][] board;
    
    /**
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row The row index of the position to validate.
     * @param col The column index of the position to validate.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their stones in a row horizontally, vertically, or diagonally.
     *
     * @param player The player to check for win condition (1 or 2).
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int player) {
        // Check all possible winning patterns on the board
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
     * Places a stone for the specified player at the given position.
     *
     * @param player The player placing the stone (1 or 2).
     * @param row The row index where the stone is placed.
     * @param col The column index where the stone is placed.
     * @return true if the stone was successfully placed, false otherwise.
     */
    public boolean placeStone(int player, int row, int col) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
            return true;
        }
        return false;
    }
    
    /**
     * Helper method to check if there are 5 consecutive stones in a specific direction.
     *
     * @param player The player whose stones we're looking for.
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment per step.
     * @param deltaCol Column increment per step.
     * @return true if 5 consecutive stones are found in the given direction, false otherwise.
     */
    private boolean checkDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row;
        int currentCol = col;
        
        // Count stones in the positive direction
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == player) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        // Reset to starting position and count in the negative direction
        currentRow = row - deltaRow;
        currentCol = col - deltaCol;
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == player) {
            count++;
            currentRow -= deltaRow;
            currentCol -= deltaCol;
        }
        
        // If we found at least 5 stones (including the starting position), we have a win
        return count >= 5;
    }
}