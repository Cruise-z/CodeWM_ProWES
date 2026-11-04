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
     * @param move an array representing the move coordinates [row, col]
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int[] move) {
        // Check if move is null
        if (move == null) {
            return false;
        }
        
        // Check if move has exactly two elements
        if (move.length != 2) {
            return false;
        }
        
        int row = move[0];
        int col = move[1];
        
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the current game state satisfies the win condition.
     * A player wins by getting five of their stones in a row horizontally, vertically, or diagonally.
     * 
     * @return true if there's a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int row = 0; row < DEFAULT_BOARD_SIZE; row++) {
            for (int col = 0; col <= DEFAULT_BOARD_SIZE - 5; col++) {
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
        for (int col = 0; col < DEFAULT_BOARD_SIZE; col++) {
            for (int row = 0; row <= DEFAULT_BOARD_SIZE - 5; row++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row+1][col] &&
                    board[row][col] == board[row+2][col] &&
                    board[row][col] == board[row+3][col] &&
                    board[row][col] == board[row+4][col]) {
                    return true;
                }
            }
        }
        
        // Check diagonal (top-left to bottom-right)
        for (int row = 0; row <= DEFAULT_BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= DEFAULT_BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row+1][col+1] &&
                    board[row][col] == board[row+2][col+2] &&
                    board[row][col] == board[row+3][col+3] &&
                    board[row][col] == board[row+4][col+4]) {
                    return true;
                }
            }
        }
        
        // Check diagonal (top-right to bottom-left)
        for (int row = 0; row <= DEFAULT_BOARD_SIZE - 5; row++) {
            for (int col = 4; col < DEFAULT_BOARD_SIZE; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row+1][col-1] &&
                    board[row][col] == board[row+2][col-2] &&
                    board[row][col] == board[row+3][col-3] &&
                    board[row][col] == board[row+4][col-4]) {
                    return true;
                }
            }
        }
        
        return false;
    }
}