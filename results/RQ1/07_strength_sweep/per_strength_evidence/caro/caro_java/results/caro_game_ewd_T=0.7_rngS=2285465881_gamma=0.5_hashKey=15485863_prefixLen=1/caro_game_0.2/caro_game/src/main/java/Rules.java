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
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five of their marks in a row horizontally, vertically, or diagonally.
     *
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerId The ID of the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerId) {
        // Check all four directions: horizontal, vertical, and two diagonals
        return checkDirection(row, col, playerId, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerId, 1, 0) ||   // Vertical
               checkDirection(row, col, playerId, 1, 1) ||   // Diagonal /
               checkDirection(row, col, playerId, 1, -1);    // Diagonal \
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     *
     * @param row The starting row index
     * @param col The starting column index
     * @param playerId The ID of the player to check
     * @param deltaRow The row increment for the direction
     * @param deltaCol The column increment for the direction
     * @return true if a winning line exists in this direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in the positive direction
        count += countInDirection(row, col, playerId, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, playerId, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     *
     * @param row The starting row index
     * @param col The starting column index
     * @param playerId The ID of the player to check
     * @param deltaRow The row increment for the direction
     * @param deltaCol The column increment for the direction
     * @return The number of consecutive pieces in this direction
     */
    private int countInDirection(int row, int col, int playerId, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == playerId) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     * This method assumes the move is valid and should only be called after validation.
     *
     * @param row The row index where the mark should be placed
     * @param col The column index where the mark should be placed
     * @param playerId The ID of the player placing the mark
     */
    public void placeMark(int row, int col, int playerId) {
        board[row][col] = playerId;
    }
    
    /**
     * Checks if the board is full (no more moves possible).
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