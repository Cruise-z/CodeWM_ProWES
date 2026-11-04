/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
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
     * Checks if a move at the specified coordinates is valid.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is empty (contains no piece)
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is empty
        return board[row][col] == 0;
    }
    
    /**
     * Records a move on the board for the current player.
     * This method assumes the move is already validated.
     *
     * @param row The row coordinate where the move is made
     * @param col The column coordinate where the move is made
     */
    public void makeMove(int row, int col) {
        board[row][col] = currentPlayer;
        // Switch to the other player
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five of their pieces in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(row, col, 0, 1)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (checkLine(row, col, 1, 0)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(row, col, 1, 1)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (checkLine(row, col, 1, -1)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there are five consecutive pieces of the same player
     * in a given direction starting from a specific position.
     *
     * @param startRow The starting row position
     * @param startCol The starting column position
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @return true if there are five consecutive pieces of the same player, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol) {
        int player = board[startRow][startCol];
        if (player == 0) {
            return false;
        }
        
        for (int i = 1; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
                return false;
            }
            
            if (board[row][col] != player) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Gets the current player's turn.
     *
     * @return The current player ID (1 or 2)
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Resets the game board to its initial empty state.
     */
    public void resetBoard() {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                board[row][col] = 0;
            }
        }
        currentPlayer = 1;
    }
}