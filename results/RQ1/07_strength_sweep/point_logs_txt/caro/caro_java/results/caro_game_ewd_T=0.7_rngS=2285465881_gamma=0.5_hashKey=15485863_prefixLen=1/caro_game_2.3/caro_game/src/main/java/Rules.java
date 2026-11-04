/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The number of consecutive stones needed to win. */
    private static final int WIN_LENGTH = 5;

    /**
     * Validates if a move is valid according to the game rules.
     * A move is valid if it's within the board boundaries and the position is empty.
     *
     * @param board The current state of the game board.
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int[][] board, int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is empty (0 means empty)
        return board[row][col] == 0;
    }

    /**
     * Checks if the last move resulted in a win condition.
     * A player wins by getting five or more of their stones in a row horizontally,
     * vertically, or diagonally.
     *
     * @param board The current state of the game board.
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerId The ID of the player who made the last move.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int[][] board, int row, int col, int playerId) {
        // Check all four directions: horizontal, vertical, diagonal down-right, diagonal down-left
        return checkDirection(board, row, col, playerId, 0, 1) ||   // Horizontal
               checkDirection(board, row, col, playerId, 1, 0) ||   // Vertical
               checkDirection(board, row, col, playerId, 1, 1) ||   // Diagonal down-right
               checkDirection(board, row, col, playerId, 1, -1);    // Diagonal down-left
    }

    /**
     * Helper method to check if there are enough consecutive stones in a given direction.
     *
     * @param board The current state of the game board.
     * @param row The starting row index.
     * @param col The starting column index.
     * @param playerId The ID of the player whose stones we're counting.
     * @param deltaRow The row increment for each step in the direction.
     * @param deltaCol The column increment for each step in the direction.
     * @return true if there are WIN_LENGTH or more consecutive stones in the direction, false otherwise.
     */
    private boolean checkDirection(int[][] board, int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 1; // Count the last stone placed
        
        // Check in the positive direction (from the last stone)
        count += countConsecutive(board, row, col, playerId, deltaRow, deltaCol);
        
        // Check in the negative direction (opposite to the last stone)
        count += countConsecutive(board, row, col, playerId, -deltaRow, -deltaCol);
        
        return count >= WIN_LENGTH;
    }

    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param board The current state of the game board.
     * @param row The starting row index.
     * @param col The starting column index.
     * @param playerId The ID of the player whose stones we're counting.
     * @param deltaRow The row increment for each step in the direction.
     * @param deltaCol The column increment for each step in the direction.
     * @return The number of consecutive stones in the specified direction.
     */
    private int countConsecutive(int[][] board, int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        // Continue while we're within the board and find stones belonging to the same player
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == playerId) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
}