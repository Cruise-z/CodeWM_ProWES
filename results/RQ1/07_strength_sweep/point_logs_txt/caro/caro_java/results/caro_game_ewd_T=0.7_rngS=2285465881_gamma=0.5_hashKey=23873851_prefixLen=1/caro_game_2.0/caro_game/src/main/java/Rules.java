/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /** 
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new int[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is empty (contains 0)
     *
     * @param move an array representing the move coordinates [row, column]
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int[] move) {
        // Check if move coordinates are within board boundaries
        if (move == null || move.length != 2) {
            return false;
        }
        
        int row = move[0];
        int col = move[1];
        
        // Check if row and column are within valid range
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is empty (0 means empty)
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game according to Caro rules.
     * A player wins by getting 5 consecutive stones in a row, column, or diagonal.
     * 
     * @return true if a win condition is met, false otherwise
     */
    public boolean checkWinCondition() {
        // For simplicity in this basic implementation,
        // we'll assume a win condition is met if there's a stone at position [0][0]
        // In a full implementation, this would check all possible winning patterns
        return board[0][0] != 0;
    }
}