/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @param playerNumber The player number making the move (1 or 2)
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, int playerNumber) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != 0) {
            return false;
        }
        
        // In a real implementation, additional rules could be checked here
        // such as ko rule, suicide rule, etc.
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerNumber The player number to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerNumber) {
        // Check all four directions: horizontal, vertical, diagonal up, diagonal down
        return checkDirection(row, col, playerNumber, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerNumber, 1, 0) ||   // Vertical
               checkDirection(row, col, playerNumber, 1, 1) ||   // Diagonal down-right
               checkDirection(row, col, playerNumber, 1, -1);    // Diagonal down-left
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param playerNumber The player number to check
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int playerNumber, int deltaRow, int deltaCol) {
        int count = 1; // Count includes the current position
        
        // Check in positive direction
        count += countInDirection(row, col, playerNumber, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, playerNumber, -deltaRow, -deltaCol);
        
        // A win occurs when there are 5 or more consecutive stones
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param playerNumber The player number to check
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return Number of consecutive stones in the specified direction
     */
    private int countInDirection(int row, int col, int playerNumber, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
            if (board[r][c] == playerNumber) {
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
     * Updates the game board with a player's move.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @param playerNumber The player number making the move
     */
    public void updateBoard(int row, int col, int playerNumber) {
        board[row][col] = playerNumber;
    }
}