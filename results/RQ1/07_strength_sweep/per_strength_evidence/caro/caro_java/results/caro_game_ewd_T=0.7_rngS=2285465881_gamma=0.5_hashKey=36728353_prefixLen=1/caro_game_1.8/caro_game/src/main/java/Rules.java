/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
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
     * Validates if a move is valid according to the game rules.
     * A move is valid if it's within the board boundaries and the position is empty.
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five consecutive stones in a row, column, or diagonal.
     *
     * @return true if there is a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // For simplicity in this basic implementation,
        // we'll just check a few example positions
        // In a full implementation, this would check all possible winning lines
        
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row][col+1] &&
                    board[row][col] == board[row][col+2] &&
                    board[row][col] == board[row][col+3] &&
                    board[row][col] == board[row][col+4]) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row <= BOARD_SIZE - 5; row++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row+1][col] &&
                    board[row][col] == board[row+2][col] &&
                    board[row][col] == board[row+3][col] &&
                    board[row][col] == board[row+4][col]) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row+1][col+1] &&
                    board[row][col] == board[row+2][col+2] &&
                    board[row][col] == board[row+3][col+3] &&
                    board[row][col] == board[row+4][col+4]) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (bottom-left to top-right)
        for (int row = 4; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row-1][col+1] &&
                    board[row][col] == board[row-2][col+2] &&
                    board[row][col] == board[row-3][col+3] &&
                    board[row][col] == board[row-4][col+4]) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Updates the game board with a player's move.
     * This method is called after a valid move is made.
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @param playerId The ID of the player making the move (1 or 2)
     */
    public void updateBoard(int row, int col, int playerId) {
        if (isValidMove(row, col)) {
            board[row][col] = playerId;
        }
    }
}