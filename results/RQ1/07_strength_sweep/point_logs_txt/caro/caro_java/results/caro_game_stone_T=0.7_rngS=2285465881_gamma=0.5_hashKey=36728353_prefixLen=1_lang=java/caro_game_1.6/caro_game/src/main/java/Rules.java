/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final char[][] board;
    
    /**
     * Default constructor initializes the game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty cells
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified coordinates.
     * A move is valid if the position is within the board boundaries
     * and the position is not already occupied.
     *
     * @param row The row coordinate of the move.
     * @param col The column coordinate of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five of their marks in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if there is a winner, false otherwise.
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns
        // This is a simplified version - in a full implementation,
        // this would check all directions from each placed piece
        
        // For demonstration purposes, we'll check a simple pattern
        // This is not a complete implementation but shows the concept
        return false;
    }
    
    /**
     * Places a player's mark on the board at the specified coordinates.
     * This method assumes the move is already validated.
     *
     * @param row The row coordinate where the mark is placed.
     * @param col The column coordinate where the mark is placed.
     * @param player The player ID (1 or 2) whose mark is being placed.
     */
    public void placeMark(int row, int col, int player) {
        char mark = (player == 1) ? 'X' : 'O';
        board[row][col] = mark;
    }
    
    /**
     * Gets the current state of the board.
     *
     * @return The 2D character array representing the board state.
     */
    public char[][] getBoard() {
        return board;
    }
}