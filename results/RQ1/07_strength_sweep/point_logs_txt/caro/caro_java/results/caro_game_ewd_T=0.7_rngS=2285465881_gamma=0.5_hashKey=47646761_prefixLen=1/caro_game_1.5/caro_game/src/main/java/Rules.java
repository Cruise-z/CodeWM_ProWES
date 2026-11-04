/**
 * Rules class defines the core rules of the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Checks if a move at the specified position is valid.
     * A move is valid if the position is within the board boundaries
     * and the cell is empty (contains no piece).
     *
     * @param row The row index of the move
     * @param col The column index of the move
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
     * A player wins by getting five of their pieces in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if there's a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row][col + 1] &&
                    board[row][col] == board[row][col + 2] &&
                    board[row][col] == board[row][col + 3] &&
                    board[row][col] == board[row][col + 4]) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row <= BOARD_SIZE - 5; row++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row + 1][col] &&
                    board[row][col] == board[row + 2][col] &&
                    board[row][col] == board[row + 3][col] &&
                    board[row][col] == board[row + 4][col]) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row + 1][col + 1] &&
                    board[row][col] == board[row + 2][col + 2] &&
                    board[row][col] == board[row + 3][col + 3] &&
                    board[row][col] == board[row + 4][col + 4]) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row + 1][col - 1] &&
                    board[row][col] == board[row + 2][col - 2] &&
                    board[row][col] == board[row + 3][col - 3] &&
                    board[row][col] == board[row + 4][col - 4]) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Places a piece on the board at the specified position.
     * This method assumes the move is already validated.
     *
     * @param row The row index where the piece is placed
     * @param col The column index where the piece is placed
     * @param player The player identifier (1 or 2)
     */
    public void placePiece(int row, int col, int player) {
        board[row][col] = player;
    }
}