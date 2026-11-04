/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It defines valid moves and win conditions.
 */
public class Rules {
    
    /** The size of the game board (n x n). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Initializes a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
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
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @param playerMark The mark to place ('X' or 'O')
     * @return true if the move was successful, false otherwise
     */
    public boolean makeMove(int row, int col, char playerMark) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = playerMark;
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     *
     * @param playerMark The mark of the player to check for a win ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerMark) {
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerMark && 
                    board[i][j+1] == playerMark && 
                    board[i][j+2] == playerMark && 
                    board[i][j+3] == playerMark && 
                    board[i][j+4] == playerMark) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == playerMark && 
                    board[i+1][j] == playerMark && 
                    board[i+2][j] == playerMark && 
                    board[i+3][j] == playerMark && 
                    board[i+4][j] == playerMark) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerMark && 
                    board[i+1][j+1] == playerMark && 
                    board[i+2][j+2] == playerMark && 
                    board[i+3][j+3] == playerMark && 
                    board[i+4][j+4] == playerMark) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (board[i][j] == playerMark && 
                    board[i+1][j-1] == playerMark && 
                    board[i+2][j-2] == playerMark && 
                    board[i+3][j-3] == playerMark && 
                    board[i+4][j-4] == playerMark) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Checks if the game board is full (no more moves possible).
     *
     * @return true if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}