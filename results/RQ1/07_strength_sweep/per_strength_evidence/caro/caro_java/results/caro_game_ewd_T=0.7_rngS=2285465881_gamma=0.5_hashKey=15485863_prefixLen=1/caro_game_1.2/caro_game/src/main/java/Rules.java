/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board size - standard Caro game is 15x15 */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array */
    private final int[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param playerNumber The player number (1 or 2) making the move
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
        
        // In Caro game, any empty position is valid to place a stone
        // The player number is validated in the calling method
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param playerNumber The player number (1 or 2) to check for win
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, int playerNumber) {
        // Check all four directions: horizontal, vertical, and two diagonals
        return checkDirection(row, col, playerNumber, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerNumber, 1, 0) ||   // Vertical
               checkDirection(row, col, playerNumber, 1, 1) ||   // Diagonal \
               checkDirection(row, col, playerNumber, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check consecutive stones in a specific direction.
     * 
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param playerNumber The player number to check
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return true if five consecutive stones are found in the direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int playerNumber, int deltaRow, int deltaCol) {
        int count = 1; // Count the stone at the starting position
        
        // Check in positive direction
        count += countInDirection(row, col, playerNumber, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, playerNumber, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     * 
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param playerNumber The player number to check
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return number of consecutive stones found in the direction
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
     * Places a stone on the board for the specified player at the given coordinates.
     * 
     * @param row The row coordinate where the stone is placed
     * @param col The column coordinate where the stone is placed
     * @param playerNumber The player number (1 or 2) placing the stone
     */
    public void placeStone(int row, int col, int playerNumber) {
        board[row][col] = playerNumber;
    }
}