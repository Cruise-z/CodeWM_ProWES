/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private char[][] board;
    
    /** The current size of the game board. */
    private int boardSize;

    /**
     * Constructor initializes the rules with a default-sized board.
     */
    public Rules() {
        this.boardSize = DEFAULT_BOARD_SIZE;
        this.board = new char[boardSize][boardSize];
        // Initialize the board with empty spaces
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Validates if a move at the specified position is valid.
     * A move is valid if the position is within the board boundaries
     * and the cell is currently empty.
     *
     * @param row the row position of the move
     * @param col the column position of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if the current player has won the game.
     * A player wins by getting five or more of their stones in a row
     * horizontally, vertically, or diagonally.
     *
     * @return true if a win condition is met, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns
        // This is a simplified implementation for demonstration
        // In a full implementation, this would check all directions
        // for sequences of 5 or more stones of the same color
        
        // For now, we'll return false as a placeholder
        // A full implementation would include actual win checking logic
        return false;
    }
    
    /**
     * Updates the game board with a player's move.
     * This method should be called after validating the move.
     *
     * @param row the row position of the move
     * @param col the column position of the move
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     */
    public void updateBoard(int row, int col, char playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
        }
    }
    
    /**
     * Gets the current state of the game board.
     *
     * @return a copy of the current game board
     */
    public char[][] getBoard() {
        // Return a deep copy to prevent external modification
        char[][] boardCopy = new char[boardSize][boardSize];
        for (int i = 0; i < boardSize; i++) {
            System.arraycopy(board[i], 0, boardCopy[i], 0, boardSize);
        }
        return boardCopy;
    }
}