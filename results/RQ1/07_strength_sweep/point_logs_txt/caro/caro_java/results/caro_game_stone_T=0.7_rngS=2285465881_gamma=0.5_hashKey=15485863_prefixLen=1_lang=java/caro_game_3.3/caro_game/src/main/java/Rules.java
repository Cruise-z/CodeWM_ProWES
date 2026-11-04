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
     * @param board The current state of the game board
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int[][] board, int row, int col) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is empty (0 means empty in our representation)
        return board[row][col] == 0;
    }

    /**
     * Checks if the last move resulted in a win condition.
     * A win occurs when a player has placed 5 or more consecutive stones
     * in a row, column, or diagonal.
     *
     * @param board The current state of the game board
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerId The ID of the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int[][] board, int row, int col, int playerId) {
        // Check all four directions: horizontal, vertical, and two diagonals
        return checkDirection(board, row, col, playerId, 0, 1) ||   // Horizontal
               checkDirection(board, row, col, playerId, 1, 0) ||   // Vertical
               checkDirection(board, row, col, playerId, 1, 1) ||   // Diagonal \
               checkDirection(board, row, col, playerId, 1, -1);    // Diagonal /
    }

    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param board The current state of the game board
     * @param row Starting row index
     * @param col Starting column index
     * @param playerId The ID of the player to check
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int[][] board, int row, int col, int playerId, 
                                   int deltaRow, int deltaCol) {
        int count = 1; // Count includes the last move
        
        // Check in the positive direction
        count += countInDirection(board, row, col, playerId, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(board, row, col, playerId, -deltaRow, -deltaCol);
        
        return count >= WIN_LENGTH;
    }

    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param board The current state of the game board
     * @param row Starting row index
     * @param col Starting column index
     * @param playerId The ID of the player to check
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return Number of consecutive stones in the given direction
     */
    private int countInDirection(int[][] board, int row, int col, int playerId, 
                                 int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE) {
            
            if (board[currentRow][currentCol] == playerId) {
                count++;
                currentRow += deltaRow;
                currentCol += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
}