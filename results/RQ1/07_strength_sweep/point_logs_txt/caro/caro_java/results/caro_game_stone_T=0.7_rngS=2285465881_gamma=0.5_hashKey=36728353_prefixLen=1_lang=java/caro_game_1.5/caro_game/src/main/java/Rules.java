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
     * @return true if the move was successfully placed, false otherwise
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
     * @param playerMark The mark of the player to check for victory
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerMark) {
        // Check rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (checkLine(i, 0, 0, 1, playerMark)) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (checkLine(0, j, 1, 0, playerMark)) {
                return true;
            }
        }
        
        // Check diagonals
        if (checkLine(0, 0, 1, 1, playerMark) || checkLine(0, BOARD_SIZE - 1, 1, -1, playerMark)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check if a line of marks exists in a given direction.
     *
     * @param startRow The starting row index
     * @param startCol The starting column index
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @param playerMark The mark to look for
     * @return true if a line of 5 consecutive marks is found, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol, char playerMark) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE) {
            if (board[row][col] == playerMark) {
                count++;
                if (count == 5) {
                    return true;
                }
            } else {
                count = 0;
            }
            
            row += deltaRow;
            col += deltaCol;
        }
        
        return false;
    }
}