/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 10;
    private final int[][] board;

    /**
     * Default constructor initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }

    /**
     * Validates if a move at the specified coordinates is valid.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is empty (contains 0)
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
        
        // Check if the position is empty
        return board[row][col] == 0;
    }

    /**
     * Checks if a player has won the game.
     * This is a simplified win condition check for demonstration purposes.
     * In a real implementation, this would check for 5 consecutive pieces in a row,
     * column, or diagonal.
     *
     * @return true if a win condition is met, false otherwise
     */
    public boolean checkWinCondition() {
        // Simplified win condition: check if there's a piece at the center
        // In a real implementation, this would be more complex
        return board[BOARD_SIZE / 2][BOARD_SIZE / 2] != 0;
    }
}