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
     * Validates if a move at the specified position is valid.
     * A move is valid if the position is within the board boundaries
     * and the cell is empty (contains 0).
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move is valid, false otherwise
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
     * Checks if the current player has won the game.
     * A player wins by getting five of their stones in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if there is a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // In a full implementation, this would check all possible winning lines
        // For now, we'll return false as a placeholder
        return false;
    }
}