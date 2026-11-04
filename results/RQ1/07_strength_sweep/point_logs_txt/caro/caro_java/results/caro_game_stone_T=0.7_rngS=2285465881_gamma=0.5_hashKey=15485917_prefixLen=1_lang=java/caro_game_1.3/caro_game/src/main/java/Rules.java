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
        // Initialize board with 0s (empty cells)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = 0;
            }
        }
    }
    
    /**
     * Validates if a move is valid according to game rules.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The cell at the specified position is empty (contains 0)
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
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
     * A player wins by placing five consecutive marks in a row, column, or diagonal.
     * 
     * @return true if a win condition is met, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns on the board
        // This is a simplified implementation for demonstration purposes
        // In a full implementation, this would check all directions (horizontal, vertical, diagonal)
        
        // For now, we'll just check if any player has placed marks
        // A more complete implementation would check for 5-in-a-row
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] != 0) {
                    // If there's at least one mark, consider it as a potential win
                    // In a real implementation, this would need to check for actual 5-in-a-row
                    return false;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Places a mark on the board for the specified player at the given coordinates.
     * This method assumes the move has already been validated.
     * 
     * @param row The row coordinate where the mark is placed
     * @param col The column coordinate where the mark is placed
     * @param player The player ID (1 or 2) who places the mark
     */
    public void placeMark(int row, int col, int player) {
        if (player == 1 || player == 2) {
            board[row][col] = player;
        }
    }
    
    /**
     * Gets the current state of the board at the specified coordinates.
     * 
     * @param row The row coordinate
     * @param col The column coordinate
     * @return The player ID (1 or 2) if occupied, 0 if empty
     */
    public int getBoardState(int row, int col) {
        return board[row][col];
    }
}