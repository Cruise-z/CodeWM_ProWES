/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                board[i][j] = ' '; // Empty cell represented by space
            }
        }
    }
    
    /**
     * Checks if a move at the specified position is valid.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     *
     * @param row the row index where the mark should be placed
     * @param col the column index where the mark should be placed
     * @param mark the player's mark ('X' or 'O')
     * @return true if the mark was successfully placed, false otherwise
     */
    public boolean placeMark(int row, int col, char mark) {
        if (isValidMove(row, col)) {
            board[row][col] = mark;
            return true;
        }
        return false;
    }
    
    /**
     * Checks if the specified player has won the game.
     *
     * @param playerMark the mark of the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerMark) {
        // Check all possible winning patterns: horizontal, vertical, diagonal
        return checkHorizontal(playerMark) || 
               checkVertical(playerMark) || 
               checkDiagonal(playerMark);
    }
    
    /**
     * Helper method to check for horizontal winning patterns.
     *
     * @param playerMark the mark of the player ('X' or 'O')
     * @return true if there's a horizontal win, false otherwise
     */
    private boolean checkHorizontal(char playerMark) {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerMark && 
                    board[i][j+1] == playerMark && 
                    board[i][j+2] == playerMark && 
                    board[i][j+3] == playerMark && 
                    board[i][j+4] == playerMark) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for vertical winning patterns.
     *
     * @param playerMark the mark of the player ('X' or 'O')
     * @return true if there's a vertical win, false otherwise
     */
    private boolean checkVertical(char playerMark) {
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == playerMark && 
                    board[i+1][j] == playerMark && 
                    board[i+2][j] == playerMark && 
                    board[i+3][j] == playerMark && 
                    board[i+4][j] == playerMark) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for diagonal winning patterns.
     *
     * @param playerMark the mark of the player ('X' or 'O')
     * @return true if there's a diagonal win, false otherwise
     */
    private boolean checkDiagonal(char playerMark) {
        // Check main diagonals (top-left to bottom-right)
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerMark && 
                    board[i+1][j+1] == playerMark && 
                    board[i+2][j+2] == playerMark && 
                    board[i+3][j+3] == playerMark && 
                    board[i+4][j+4] == playerMark) {
                    return true;
                }
            }
        }
        
        // Check anti-diagonals (top-right to bottom-left)
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 4; j < DEFAULT_BOARD_SIZE; j++) {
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
     * Checks if the game board is full (no more moves available).
     *
     * @return true if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}