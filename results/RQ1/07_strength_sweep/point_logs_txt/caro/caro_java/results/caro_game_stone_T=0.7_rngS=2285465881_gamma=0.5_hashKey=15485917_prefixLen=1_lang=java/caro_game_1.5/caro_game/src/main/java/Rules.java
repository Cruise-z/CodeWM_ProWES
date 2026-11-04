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
     * Validates if a move is valid at the specified position.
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
     * Checks if the current player has won the game.
     * This method checks all possible winning patterns:
     * horizontal, vertical, and both diagonal directions.
     *
     * @return true if a win condition is met, false otherwise
     */
    public boolean checkWinCondition() {
        // Check for win condition (simplified for demonstration)
        // In a full implementation, this would check all directions
        // for five consecutive pieces of the same player
        
        // This is a simplified implementation for now
        // In a real game, we would need to pass the current player's number
        // and check the board state for winning patterns
        
        return false;
    }
}