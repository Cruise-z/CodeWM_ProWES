/**
 * Rules class defines the core rules of the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The size of the Caro board (15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move is valid according to Caro game rules.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if a player has won the game after making a move.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param player The player who made the move ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char player) {
        // Check horizontal, vertical, and diagonal lines
        return checkDirection(row, col, player, 0, 1) || // Horizontal
               checkDirection(row, col, player, 1, 0) || // Vertical
               checkDirection(row, col, player, 1, 1) || // Diagonal \
               checkDirection(row, col, player, 1, -1);  // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param player The player to check for
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, char player, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in the positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        // A win occurs when there are 5 or more consecutive pieces
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param player The player to check for
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return Number of consecutive pieces found in the specified direction
     */
    private int countInDirection(int row, int col, char player, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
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
     * Places a player's stone on the board at the specified position.
     * 
     * @param row The row index where the stone should be placed
     * @param col The column index where the stone should be placed
     * @param player The player placing the stone ('X' or 'O')
     * @return true if the stone was placed successfully, false otherwise
     */
    public boolean placeStone(int row, int col, char player) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
            return true;
        }
        return false;
    }
    
    /**
     * Gets the current state of the board.
     * 
     * @return A 2D character array representing the board state
     */
    public char[][] getBoard() {
        return board;
    }
}