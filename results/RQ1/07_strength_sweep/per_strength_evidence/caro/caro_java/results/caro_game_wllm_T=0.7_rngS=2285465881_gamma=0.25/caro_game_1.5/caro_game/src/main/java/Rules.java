/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board representation - 2D array where 0 = empty, 1 = player1, 2 = player2. */
    private final int[][] board;
    
    /** Current board size. */
    private final int boardSize;
    
    /**
     * Constructs a new Rules instance with a default board size.
     */
    public Rules() {
        this(DEFAULT_BOARD_SIZE);
    }
    
    /**
     * Constructs a new Rules instance with a specified board size.
     *
     * @param boardSize The size of the square game board.
     */
    public Rules(int boardSize) {
        this.boardSize = boardSize;
        this.board = new int[boardSize][boardSize];
    }
    
    /**
     * Checks if a move at the given position is valid.
     * A move is valid if the position is within the board boundaries and the cell is empty.
     *
     * @param row The row index of the position.
     * @param col The column index of the position.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the cell is empty (0)
        return board[row][col] == 0;
    }
    
    /**
     * Records a move on the board.
     * This method updates the board state after a valid move.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @param player The player making the move (1 for player1, 2 for player2).
     * @return true if the move was successfully recorded, false otherwise.
     */
    public boolean recordMove(int row, int col, int player) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = player;
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five consecutive marks in a row, column, or diagonal.
     *
     * @param player The player to check for winning condition (1 for player1, 2 for player2).
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int player) {
        // Check all possible winning patterns
        return checkRows(player) || 
               checkColumns(player) || 
               checkDiagonals(player) ||
               checkAntiDiagonals(player);
    }
    
    /**
     * Helper method to check for winning condition in rows.
     *
     * @param player The player to check.
     * @return true if player has five consecutive marks in any row, false otherwise.
     */
    private boolean checkRows(int player) {
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col <= boardSize - 5; col++) {
                if (checkConsecutiveInDirection(row, col, 0, 1, player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for winning condition in columns.
     *
     * @param player The player to check.
     * @return true if player has five consecutive marks in any column, false otherwise.
     */
    private boolean checkColumns(int player) {
        for (int col = 0; col < boardSize; col++) {
            for (int row = 0; row <= boardSize - 5; row++) {
                if (checkConsecutiveInDirection(row, col, 1, 0, player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for winning condition in diagonals.
     *
     * @param player The player to check.
     * @return true if player has five consecutive marks in any diagonal, false otherwise.
     */
    private boolean checkDiagonals(int player) {
        for (int row = 0; row <= boardSize - 5; row++) {
            for (int col = 0; col <= boardSize - 5; col++) {
                if (checkConsecutiveInDirection(row, col, 1, 1, player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for winning condition in anti-diagonals.
     *
     * @param player The player to check.
     * @return true if player has five consecutive marks in any anti-diagonal, false otherwise.
     */
    private boolean checkAntiDiagonals(int player) {
        for (int row = 0; row <= boardSize - 5; row++) {
            for (int col = 4; col < boardSize; col++) {
                if (checkConsecutiveInDirection(row, col, 1, -1, player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for five consecutive marks in a specific direction.
     *
     * @param startRow Starting row index.
     * @param startCol Starting column index.
     * @param deltaRow Row increment per step.
     * @param deltaCol Column increment per step.
     * @param player The player to check.
     * @return true if there are five consecutive marks in the specified direction, false otherwise.
     */
    private boolean checkConsecutiveInDirection(int startRow, int startCol, int deltaRow, int deltaCol, int player) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check bounds
            if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
                return false;
            }
            
            // Check if current cell matches the player
            if (board[row][col] != player) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Checks if the game board is full (no empty cells left).
     * This indicates a draw condition.
     *
     * @return true if the board is full, false otherwise.
     */
    public boolean isBoardFull() {
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                if (board[row][col] == 0) {
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * Resets the game board to its initial empty state.
     */
    public void resetBoard() {
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                board[row][col] = 0;
            }
        }
    }
}