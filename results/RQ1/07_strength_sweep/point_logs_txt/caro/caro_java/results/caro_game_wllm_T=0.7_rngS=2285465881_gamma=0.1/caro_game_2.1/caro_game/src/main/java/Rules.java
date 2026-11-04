/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** 2D array representing the game board. */
    private final int[][] board;
    
    /** 
     * Constructor initializes the game board with default empty cells.
     * Each cell is initialized to 0, indicating an empty position.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with empty cells (0)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = 0;
            }
        }
    }
    
    /**
     * Validates whether a move at the specified position is valid.
     * A move is valid if:
     * 1. The position is within the board boundaries
     * 2. The position is currently empty (contains 0)
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if position is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the game has reached a win condition.
     * This method checks for five consecutive stones in a row, column, or diagonal.
     * 
     * @return true if a player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns on the board
        // For simplicity, we'll check horizontal, vertical, and both diagonals
        // This is a simplified implementation; a full implementation would check
        // all possible lines of 5 consecutive stones
        
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] != 0 && 
                    board[i][j] == board[i][j+1] && 
                    board[i][j] == board[i][j+2] && 
                    board[i][j] == board[i][j+3] && 
                    board[i][j] == board[i][j+4]) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] != 0 && 
                    board[i][j] == board[i+1][j] && 
                    board[i][j] == board[i+2][j] && 
                    board[i][j] == board[i+3][j] && 
                    board[i][j] == board[i+4][j]) {
                    return true;
                }
            }
        }
        
        // Check diagonal (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] != 0 && 
                    board[i][j] == board[i+1][j+1] && 
                    board[i][j] == board[i+2][j+2] && 
                    board[i][j] == board[i+3][j+3] && 
                    board[i][j] == board[i+4][j+4]) {
                    return true;
                }
            }
        }
        
        // Check diagonal (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (board[i][j] != 0 && 
                    board[i][j] == board[i+1][j-1] && 
                    board[i][j] == board[i+2][j-2] && 
                    board[i][j] == board[i+3][j-3] && 
                    board[i][j] == board[i+4][j-4]) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Updates the game board with a player's move.
     * This method should be called after validating the move.
     * 
     * @param row the row index where the move is made
     * @param col the column index where the move is made
     * @param player the player making the move (1 or 2)
     */
    public void makeMove(int row, int col, int player) {
        if (player != 1 && player != 2) {
            throw new IllegalArgumentException("Player must be either 1 or 2");
        }
        board[row][col] = player;
    }
    
    /**
     * Gets the current state of a specific cell on the board.
     * 
     * @param row the row index of the cell
     * @param col the column index of the cell
     * @return the value of the cell (0 for empty, 1 for player1, 2 for player2)
     */
    public int getCellState(int row, int col) {
        return board[row][col];
    }
}