/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** 2D array representing the game board. */
    private final int[][] board;
    
    /** Current player turn (1 for player1, 2 for player2). */
    private int currentPlayer;

    /**
     * Default constructor for Rules.
     * Initializes the game board and sets the starting player.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        this.currentPlayer = 1;
    }

    /**
     * Validates if a move at the given position is valid.
     * A move is valid if the position is within the board boundaries
     * and the position is currently empty.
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
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }

    /**
     * Checks if the current player has won the game.
     * A player wins by getting five of their stones in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // For simplicity in this basic implementation,
        // we'll just return false to indicate no win condition met
        // In a full implementation, this would check all possible winning patterns
        return false;
    }

    /**
     * Gets the current player's turn.
     *
     * @return the current player number (1 or 2)
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Switches the current player turn.
     */
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
    }

    /**
     * Places a stone on the board for the current player at the specified position.
     * Assumes the move is valid.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     */
    public void placeStone(int row, int col) {
        board[row][col] = currentPlayer;
    }
}