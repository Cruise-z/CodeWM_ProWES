/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /**
     * Default constructor initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return True if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * 
     * @param playerNumber The player number (1 or 2) to check for win
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @return True if the player has won, false otherwise
     */
    public boolean checkWinCondition(int playerNumber, int row, int col) {
        if (board[row][col] != playerNumber) {
            return false;
        }
        
        // Check all four directions: horizontal, vertical, diagonal down-right, diagonal down-left
        return checkDirection(playerNumber, row, col, 0, 1) ||   // Horizontal
               checkDirection(playerNumber, row, col, 1, 0) ||   // Vertical
               checkDirection(playerNumber, row, col, 1, 1) ||   // Diagonal down-right
               checkDirection(playerNumber, row, col, 1, -1);    // Diagonal down-left
    }
    
    /**
     * Helper method to check for winning condition in a specific direction.
     * 
     * @param playerNumber The player number (1 or 2) to check for win
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return True if there are 5 consecutive pieces in the specified direction, false otherwise
     */
    private boolean checkDirection(int playerNumber, int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the piece at the starting position
        
        // Check in the positive direction
        count += countInDirection(playerNumber, row, col, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(playerNumber, row, col, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param playerNumber The player number (1 or 2) to check for win
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return Number of consecutive pieces in the specified direction
     */
    private int countInDirection(int playerNumber, int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == playerNumber) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Places a piece on the board for the specified player at the given coordinates.
     * 
     * @param playerNumber The player number (1 or 2) placing the piece
     * @param row The row coordinate where the piece is placed
     * @param col The column coordinate where the piece is placed
     * @return True if the piece was successfully placed, false otherwise
     */
    public boolean placePiece(int playerNumber, int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = playerNumber;
        return true;
    }
    
    /**
     * Checks if the game board is full (no more moves possible).
     * 
     * @return True if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}