/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final char[][] board;
    
    /** 
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Validates if a move is allowed at the specified position.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return True if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if a player has won the game after making a move.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the player who made the move.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char symbol) {
        // Store the symbol in the board temporarily for checking
        board[row][col] = symbol;
        
        boolean win = checkDirection(row, col, symbol, 0, 1) || // Horizontal
                      checkDirection(row, col, symbol, 1, 0) || // Vertical
                      checkDirection(row, col, symbol, 1, 1) || // Diagonal /
                      checkDirection(row, col, symbol, 1, -1);  // Diagonal \
        
        // Restore the board state
        board[row][col] = ' ';
        
        return win;
    }
    
    /**
     * Helper method to check for winning condition in a specific direction.
     * 
     * @param row Starting row index.
     * @param col Starting column index.
     * @param symbol The player's symbol.
     * @param deltaRow Row increment for direction checking.
     * @param deltaCol Column increment for direction checking.
     * @return True if there are 5 consecutive symbols in the specified direction, false otherwise.
     */
    private boolean checkDirection(int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in positive direction
        count += countInDirection(row, col, symbol, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, symbol, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive symbols in one direction.
     * 
     * @param row Starting row index.
     * @param col Starting column index.
     * @param symbol The player's symbol.
     * @param deltaRow Row increment for direction checking.
     * @param deltaCol Column increment for direction checking.
     * @return Number of consecutive symbols in the specified direction.
     */
    private int countInDirection(int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE && board[r][c] == symbol) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }
        
        return count;
    }
}