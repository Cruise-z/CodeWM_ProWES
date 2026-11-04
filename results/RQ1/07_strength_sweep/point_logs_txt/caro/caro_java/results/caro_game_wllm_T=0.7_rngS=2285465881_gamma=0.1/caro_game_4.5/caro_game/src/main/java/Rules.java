/**
 * Rules class defines the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array */
    private final char[][] board;
    
    /**
     * Default constructor initializes the game board with empty cells.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     * Empty cells are represented by a space character.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * A move is valid if:
     * 1. The position is within the board boundaries
     * 2. The position is not already occupied
     * 
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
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
     * Checks if a player has won the game.
     * A player wins by getting five or more of their stones in a row,
     * either horizontally, vertically, or diagonally.
     * 
     * @return true if there's a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // In a full implementation, this would check for winning patterns
        // For now, we'll return false to indicate no win condition met
        return false;
    }
    
    /**
     * Places a stone on the board at the specified position.
     * This method assumes the move is already validated.
     * 
     * @param row the row index where the stone is placed
     * @param col the column index where the stone is placed
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     */
    public void placeStone(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
    
    /**
     * Gets the current state of the board.
     * 
     * @return a 2D array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}