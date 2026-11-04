/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It defines valid moves and win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Initializes a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with 0 (empty positions)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = 0;
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     *
     * @param move The move to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(Move move) {
        // Check if coordinates are within board boundaries
        if (move.getRow() < 0 || move.getRow() >= BOARD_SIZE ||
            move.getCol() < 0 || move.getCol() >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[move.getRow()][move.getCol()] != 0) {
            return false;
        }
        
        // If all checks pass, the move is valid
        return true;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five or more of their stones in a row horizontally,
     * vertically, or diagonally.
     *
     * @param player The player to check for winning condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player) {
        // Check all possible winning patterns on the board
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] == player) {
                    // Check horizontal win
                    if (checkDirection(row, col, 0, 1, player)) {
                        return true;
                    }
                    // Check vertical win
                    if (checkDirection(row, col, 1, 0, player)) {
                        return true;
                    }
                    // Check diagonal win (top-left to bottom-right)
                    if (checkDirection(row, col, 1, 1, player)) {
                        return true;
                    }
                    // Check anti-diagonal win (top-right to bottom-left)
                    if (checkDirection(row, col, 1, -1, player)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param startRow The starting row index
     * @param startCol The starting column index
     * @param deltaRow The row increment for checking consecutive positions
     * @param deltaCol The column increment for checking consecutive positions
     * @param player The player whose stones we're looking for
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, int player) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        // Count consecutive stones in the specified direction
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE &&
               board[row][col] == player) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        // Return true if we found at least 5 consecutive stones
        return count >= 5;
    }
    
    /**
     * Applies a move to the game board.
     *
     * @param move The move to apply
     * @param player The player making the move
     * @return true if the move was successfully applied, false otherwise
     */
    public boolean applyMove(Move move, int player) {
        if (!isValidMove(move)) {
            return false;
        }
        
        board[move.getRow()][move.getCol()] = player;
        return true;
    }
    
    /**
     * Gets the current state of the game board.
     *
     * @return A 2D array representing the current board state
     */
    public int[][] getBoard() {
        return board;
    }
}