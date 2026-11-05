/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board used for game play. */
    private final int[][] board;
    
    /** Current player turn (1 or 2). */
    private int currentPlayer;
    
    /**
     * Constructor initializes the game board and sets the current player.
     */
    public Rules() {
        this.board = new int[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 1;
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param row Row coordinate of the move
     * @param col Column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     * 
     * @param row Row coordinate of the last move
     * @param col Column coordinate of the last move
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col) {
        int player = board[row][col];
        
        // Check horizontal
        if (checkDirection(row, col, 0, 1, player)) {
            return true;
        }
        
        // Check vertical
        if (checkDirection(row, col, 1, 0, player)) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(row, col, 1, 1, player)) {
            return true;
        }
        
        // Check diagonal (bottom-left to top-right)
        if (checkDirection(row, col, 1, -1, player)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there's a winning sequence in a specific direction.
     * 
     * @param row Starting row
     * @param col Starting column
     * @param deltaRow Row increment for direction
     * @param deltaCol Column increment for direction
     * @param player The player to check for
     * @return true if five consecutive stones of the player exist in that direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current stone
        
        // Check positive direction
        int r = row + deltaRow;
        int c = col + deltaCol;
        while (r >= 0 && r < DEFAULT_BOARD_SIZE && c >= 0 && c < DEFAULT_BOARD_SIZE && board[r][c] == player) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }
        
        // Check negative direction
        r = row - deltaRow;
        c = col - deltaCol;
        while (r >= 0 && r < DEFAULT_BOARD_SIZE && c >= 0 && c < DEFAULT_BOARD_SIZE && board[r][c] == player) {
            count++;
            r -= deltaRow;
            c -= deltaCol;
        }
        
        return count >= 5;
    }
    
    /**
     * Places a stone on the board for the current player.
     * 
     * @param row Row coordinate where to place the stone
     * @param col Column coordinate where to place the stone
     * @return true if the stone was placed successfully, false otherwise
     */
    public boolean placeStone(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        return true;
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
     * @return Current player number (1 or 2)
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }
}