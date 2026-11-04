/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array */
    private final char[][] board;
    
    /**
     * Constructor initializes the game board with empty spaces.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty spaces.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     * A move is valid if it's within the board boundaries and the position is empty.
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the move is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Records a move on the game board.
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @param symbol The symbol to place on the board
     * @return true if the move was successfully recorded, false otherwise
     */
    public boolean recordMove(int row, int col, char symbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = symbol;
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their symbols in a row horizontally, vertically, or diagonally.
     *
     * @param symbol The symbol of the player to check for a win
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char symbol) {
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (checkConsecutive(i, j, 0, 1, symbol)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (checkConsecutive(i, j, 1, 0, symbol)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (checkConsecutive(i, j, 1, 1, symbol)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (checkConsecutive(i, j, 1, -1, symbol)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check for consecutive symbols in a specific direction.
     *
     * @param startRow The starting row index
     * @param startCol The starting column index
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @param symbol The symbol to check for
     * @return true if five consecutive symbols are found, false otherwise
     */
    private boolean checkConsecutive(int startRow, int startCol, int deltaRow, int deltaCol, char symbol) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check if we're still within the board boundaries
            if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
                return false;
            }
            
            // Check if the current cell matches the symbol
            if (board[row][col] != symbol) {
                return false;
            }
        }
        
        return true;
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