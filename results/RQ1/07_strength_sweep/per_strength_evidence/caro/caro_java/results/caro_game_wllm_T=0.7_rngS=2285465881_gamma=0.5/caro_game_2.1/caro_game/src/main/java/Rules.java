/**
 * Rules class defines the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board representation - 2D array where 0 = empty, 1 = player1, 2 = player2. */
    private final int[][] board;
    
    /** Current player turn (1 or 2). */
    private int currentPlayer;
    
    /**
     * Constructs a new Rules instance with a default-sized board.
     */
    public Rules() {
        this.board = new int[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 1; // Player 1 starts
    }
    
    /**
     * Validates if a move at the given position is valid.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five consecutive stones in a row, column, or diagonal.
     *
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col) {
        int player = getCurrentPlayer();
        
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
     * Updates the board with a player's move.
     * 
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean makeMoveOnBoard(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = getCurrentPlayer();
        switchPlayer();
        return true;
    }
    
    /**
     * Gets the current player.
     * 
     * @return the current player (1 or 2)
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Switches the current player to the other player.
     */
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row starting row index
     * @param col starting column index
     * @param deltaRow row increment for direction
     * @param deltaCol column increment for direction
     * @param player the player to check for
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, player);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, player);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     * 
     * @param row starting row index
     * @param col starting column index
     * @param deltaRow row increment for direction
     * @param deltaCol column increment for direction
     * @param player the player to check for
     * @return number of consecutive stones found in the specified direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < DEFAULT_BOARD_SIZE && c >= 0 && c < DEFAULT_BOARD_SIZE) {
            if (board[r][c] == player) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
}