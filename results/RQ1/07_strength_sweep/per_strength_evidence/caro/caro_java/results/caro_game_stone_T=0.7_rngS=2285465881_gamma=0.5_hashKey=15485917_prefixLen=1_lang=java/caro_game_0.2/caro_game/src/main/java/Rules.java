/**
 * Rules class implements the core game rules for the Caro game.
 * This class validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * A move is valid if it's within the board boundaries and the position is empty.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five of their stones in a row horizontally, vertically, or diagonally.
     *
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @param playerId the ID of the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerId) {
        // Check all four directions: horizontal, vertical, diagonal (top-left to bottom-right),
        // and diagonal (bottom-left to top-right)
        return checkDirection(row, col, playerId, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerId, 1, 0) ||   // Vertical
               checkDirection(row, col, playerId, 1, 1) ||   // Diagonal \
               checkDirection(row, col, playerId, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row the starting row index
     * @param col the starting column index
     * @param playerId the ID of the player to check for
     * @param deltaRow the row increment for each step in the direction
     * @param deltaCol the column increment for each step in the direction
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 1; // Count the current stone
        
        // Check in the positive direction
        count += countInDirection(row, col, playerId, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, playerId, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param row the starting row index
     * @param col the starting column index
     * @param playerId the ID of the player to check for
     * @param deltaRow the row increment for each step
     * @param deltaCol the column increment for each step
     * @return the number of consecutive stones in the specified direction
     */
    private int countInDirection(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
            if (board[r][c] == playerId) {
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
     * Places a stone on the board at the specified position.
     * This method should be called after validating the move.
     *
     * @param row the row index where the stone is placed
     * @param col the column index where the stone is placed
     * @param playerId the ID of the player placing the stone
     */
    public void placeStone(int row, int col, int playerId) {
        board[row][col] = playerId;
    }
}