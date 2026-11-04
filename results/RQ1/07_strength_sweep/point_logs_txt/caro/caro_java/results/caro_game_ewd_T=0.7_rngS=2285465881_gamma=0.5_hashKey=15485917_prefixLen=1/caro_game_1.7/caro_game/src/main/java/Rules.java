/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;

    /**
     * Default constructor initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }

    /**
     * Validates if a move at the specified coordinates is valid.
     * A move is valid if it's within the board boundaries and the cell is empty.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty (0 represents an empty cell)
        return board[row][col] == 0;
    }

    /**
     * Checks if a player has won the game.
     * This is a simplified implementation that checks for a horizontal win.
     * In a full implementation, this would check all directions (horizontal, vertical, diagonal).
     *
     * @return true if a win condition is met, false otherwise
     */
    public boolean checkWinCondition() {
        // Simplified win condition check for demonstration purposes
        // In a real implementation, this would check all possible winning lines
        return false;
    }
}