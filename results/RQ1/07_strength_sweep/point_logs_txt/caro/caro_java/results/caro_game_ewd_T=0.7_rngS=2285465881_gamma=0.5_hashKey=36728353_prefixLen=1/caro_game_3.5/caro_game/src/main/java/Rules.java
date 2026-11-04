/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (19x19 by default). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Initializes a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * A move is valid if the position is within the board boundaries
     * and the position is currently empty.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five consecutive stones in a row,
     * column, or diagonal.
     *
     * @param player The player number (1 or 2)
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
     * Helper method to check for a winning sequence in a given direction.
     *
     * @param startRow The starting row coordinate
     * @param startCol The starting column coordinate
     * @param deltaRow The row step for checking consecutive positions
     * @param deltaCol The column step for checking consecutive positions
     * @param player The player number (1 or 2)
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, int player) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        // Count consecutive stones in the specified direction
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE 
               && board[row][col] == player) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        // Check if we have 5 consecutive stones (a win)
        return count >= 5;
    }
    
    /**
     * Places a stone on the board for the specified player at the given position.
     * Assumes the move is valid (should be validated beforehand).
     *
     * @param row The row coordinate to place the stone
     * @param col The column coordinate to place the stone
     * @param player The player number (1 or 2)
     */
    public void placeStone(int row, int col, int player) {
        board[row][col] = player;
    }
}