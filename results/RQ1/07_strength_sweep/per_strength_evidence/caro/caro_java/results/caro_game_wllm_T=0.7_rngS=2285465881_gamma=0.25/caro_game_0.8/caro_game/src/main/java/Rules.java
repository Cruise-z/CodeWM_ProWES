/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board representation - 2D array where 0 means empty, 1 means player1, 2 means player2. */
    private final int[][] board;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new int[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @param player The player making the move (1 or 2).
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col, int player) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // Check if the player is valid (1 or 2)
        if (player != 1 && player != 2) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if a player has won the game.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param player The player who made the last move.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, int player) {
        // Check for win in all four directions: horizontal, vertical, diagonal up, diagonal down
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal down-right
               checkDirection(row, col, player, 1, -1);    // Diagonal down-left
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row index.
     * @param col Starting column index.
     * @param player The player to check for.
     * @param deltaRow Row increment for direction.
     * @param deltaCol Column increment for direction.
     * @return true if a winning sequence is found, false otherwise.
     */
    private boolean checkDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        // Win condition is 5 in a row
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in a given direction.
     * 
     * @param row Starting row index.
     * @param col Starting column index.
     * @param player The player to check for.
     * @param deltaRow Row increment for direction.
     * @param deltaCol Column increment for direction.
     * @return Number of consecutive pieces in the specified direction.
     */
    private int countInDirection(int row, int col, int player, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < DEFAULT_BOARD_SIZE && 
               currentCol >= 0 && currentCol < DEFAULT_BOARD_SIZE &&
               board[currentRow][currentCol] == player) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Updates the game board with a player's move.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @param player The player making the move (1 or 2).
     */
    public void updateBoard(int row, int col, int player) {
        if (isValidMove(row, col, player)) {
            board[row][col] = player;
        }
    }
    
    /**
     * Checks if the board is full (no more moves possible).
     * 
     * @return true if the board is full, false otherwise.
     */
    public boolean isBoardFull() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}