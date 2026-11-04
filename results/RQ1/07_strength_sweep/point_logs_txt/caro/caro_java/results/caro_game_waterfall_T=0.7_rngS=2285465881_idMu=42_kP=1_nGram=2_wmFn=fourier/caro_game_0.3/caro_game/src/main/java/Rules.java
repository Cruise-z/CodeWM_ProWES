/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** Game board represented as a 2D array. */
    private final int[][] board;
    
    /** Current player turn (1 or 2). */
    private int currentPlayer;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        this.currentPlayer = 1;
    }
    
    /**
     * Validates if a move at the specified coordinates is valid.
     * A move is valid if:
     * 1. Coordinates are within the board boundaries
     * 2. The position is empty (contains no piece)
     *
     * @param row The row coordinate to validate
     * @param col The column coordinate to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if position is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five of their pieces in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns
        return checkHorizontal() || checkVertical() || checkDiagonal();
    }
    
    /**
     * Checks for a horizontal winning pattern.
     *
     * @return true if there's a horizontal win, false otherwise
     */
    private boolean checkHorizontal() {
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
        return false;
    }
    
    /**
     * Checks for a vertical winning pattern.
     *
     * @return true if there's a vertical win, false otherwise
     */
    private boolean checkVertical() {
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
        return false;
    }
    
    /**
     * Checks for a diagonal winning pattern.
     *
     * @return true if there's a diagonal win, false otherwise
     */
    private boolean checkDiagonal() {
        // Check main diagonal (top-left to bottom-right)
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
        
        // Check anti-diagonal (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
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
    
    /**
     * Places a piece on the board for the current player at the specified coordinates.
     * This method assumes the move is already validated.
     *
     * @param row The row coordinate to place the piece
     * @param col The column coordinate to place the piece
     */
    public void placePiece(int row, int col) {
        board[row][col] = currentPlayer;
    }
    
    /**
     * Switches the current player turn.
     */
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
    }
    
    /**
     * Gets the current player.
     *
     * @return The current player ID (1 or 2)
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }
}