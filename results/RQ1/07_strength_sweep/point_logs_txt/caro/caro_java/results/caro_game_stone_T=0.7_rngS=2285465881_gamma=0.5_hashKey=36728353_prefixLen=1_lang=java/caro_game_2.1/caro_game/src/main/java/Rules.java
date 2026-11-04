/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It defines valid moves and win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Initializes a new Rules instance with an empty game board.
     * The board is initialized with empty spaces.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty spaces.
     * Each cell is initialized to a space character representing an empty position.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move at the specified position is valid.
     * A move is valid if the position is within the board boundaries
     * and the position is currently empty.
     *
     * @param row The row index of the position to check
     * @param col The column index of the position to check
     * @return true if the move is valid, false otherwise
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
     * Checks if the specified player has won the game.
     * A player wins by getting five consecutive stones in a row,
     * column, or diagonal.
     *
     * @param player The player to check for a win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char player) {
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(row, col, 0, 1, player)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (checkLine(row, col, 1, 0, player)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(row, col, 1, 1, player)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (checkLine(row, col, 1, -1, player)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there are five consecutive stones of the same player
     * in a specified direction starting from a given position.
     *
     * @param startRow The starting row index
     * @param startCol The starting column index
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @param player The player to check for consecutive stones
     * @return true if five consecutive stones are found, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol, char player) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check if the current position is valid and contains the player's stone
            if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE 
                || board[row][col] != player) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Places a stone of the specified player at the given position on the board.
     * This method assumes the move is valid and does not perform validation.
     *
     * @param row The row index where the stone should be placed
     * @param col The column index where the stone should be placed
     * @param player The player who places the stone ('X' or 'O')
     */
    public void placeStone(int row, int col, char player) {
        board[row][col] = player;
    }
}