/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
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
        // Initialize board with empty cells
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move at the specified position is valid.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The cell at the specified position is empty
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
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their marks in a row horizontally, vertically, or diagonally.
     *
     * @param player the player identifier (1 or 2)
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player) {
        char mark = (player == 1) ? 'X' : 'O';
        
        // Check all possible winning patterns
        return checkHorizontal(mark) || 
               checkVertical(mark) || 
               checkDiagonal(mark) ||
               checkAntiDiagonal(mark);
    }
    
    /**
     * Helper method to check for horizontal winning pattern.
     *
     * @param mark the player's mark to check
     * @return true if a horizontal winning pattern exists, false otherwise
     */
    private boolean checkHorizontal(char mark) {
        for (int row = 0; row < DEFAULT_BOARD_SIZE; row++) {
            for (int col = 0; col <= DEFAULT_BOARD_SIZE - 5; col++) {
                if (board[row][col] == mark &&
                    board[row][col + 1] == mark &&
                    board[row][col + 2] == mark &&
                    board[row][col + 3] == mark &&
                    board[row][col + 4] == mark) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for vertical winning pattern.
     *
     * @param mark the player's mark to check
     * @return true if a vertical winning pattern exists, false otherwise
     */
    private boolean checkVertical(char mark) {
        for (int col = 0; col < DEFAULT_BOARD_SIZE; col++) {
            for (int row = 0; row <= DEFAULT_BOARD_SIZE - 5; row++) {
                if (board[row][col] == mark &&
                    board[row + 1][col] == mark &&
                    board[row + 2][col] == mark &&
                    board[row + 3][col] == mark &&
                    board[row + 4][col] == mark) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for diagonal winning pattern.
     *
     * @param mark the player's mark to check
     * @return true if a diagonal winning pattern exists, false otherwise
     */
    private boolean checkDiagonal(char mark) {
        for (int row = 0; row <= DEFAULT_BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= DEFAULT_BOARD_SIZE - 5; col++) {
                if (board[row][col] == mark &&
                    board[row + 1][col + 1] == mark &&
                    board[row + 2][col + 2] == mark &&
                    board[row + 3][col + 3] == mark &&
                    board[row + 4][col + 4] == mark) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for anti-diagonal winning pattern.
     *
     * @param mark the player's mark to check
     * @return true if an anti-diagonal winning pattern exists, false otherwise
     */
    private boolean checkAntiDiagonal(char mark) {
        for (int row = 0; row <= DEFAULT_BOARD_SIZE - 5; row++) {
            for (int col = 4; col < DEFAULT_BOARD_SIZE; col++) {
                if (board[row][col] == mark &&
                    board[row + 1][col - 1] == mark &&
                    board[row + 2][col - 2] == mark &&
                    board[row + 3][col - 3] == mark &&
                    board[row + 4][col - 4] == mark) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Places a mark on the board at the specified position.
     * This method assumes the move has already been validated.
     *
     * @param row the row index where the mark should be placed
     * @param col the column index where the mark should be placed
     * @param player the player identifier (1 or 2)
     */
    public void placeMark(int row, int col, int player) {
        char mark = (player == 1) ? 'X' : 'O';
        board[row][col] = mark;
    }
    
    /**
     * Checks if the game board is full (no empty cells left).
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