/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks for win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board representation - 2D array to store game state. */
    private final int[][] board;
    
    /** Current player turn - 1 for player1, 2 for player2. */
    private int currentPlayer;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new int[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 1;
    }
    
    /**
     * Validates if a move is allowed at the given position.
     * 
     * @param row The row position to validate
     * @param col The column position to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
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
     * @param row The row position of the last move
     * @param col The column position of the last move
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col) {
        int player = board[row][col];
        
        // Check horizontal line
        if (checkDirection(row, col, 0, 1, player)) {
            return true;
        }
        
        // Check vertical line
        if (checkDirection(row, col, 1, 0, player)) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(row, col, 1, 1, player)) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        if (checkDirection(row, col, 1, -1, player)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check for winning line in a specific direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param player The player to check for
     * @return true if a winning line is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, int player) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, player);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, player);
        
        return count >= 5; // Win condition: 5 in a row
    }
    
    /**
     * Helper method to count stones in one direction.
     * 
     * @param row Starting row position
     * @param col Starting column position
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param player The player to check for
     * @return Number of consecutive stones in the given direction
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
    
    /**
     * Places a stone on the board for the current player.
     * 
     * @param row The row position to place the stone
     * @param col The column position to place the stone
     * @return true if the stone was placed successfully, false otherwise
     */
    public boolean placeStone(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
        return true;
    }
    
    /**
     * Gets the current player's turn.
     * 
     * @return 1 for player1, 2 for player2
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }
}