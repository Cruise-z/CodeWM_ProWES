/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board representation - 2D array where 0 = empty, 1 = player1, 2 = player2 */
    private final int[][] board;
    
    /** Current board size */
    private final int boardSize;
    
    /**
     * Constructor initializes the rules with a default board size.
     */
    public Rules() {
        this(DEFAULT_BOARD_SIZE);
    }
    
    /**
     * Constructor initializes the rules with a specified board size.
     *
     * @param boardSize the size of the game board
     */
    public Rules(int boardSize) {
        this.boardSize = boardSize;
        this.board = new int[boardSize][boardSize];
    }
    
    /**
     * Validates if a move is valid according to the game rules.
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
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if position is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting 5 consecutive marks in a row, column, or diagonal.
     *
     * @param player the player to check for win condition (1 for player1, 2 for player2)
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player) {
        // Check all possible winning patterns
        return checkRows(player) || 
               checkColumns(player) || 
               checkDiagonals(player) ||
               checkAntiDiagonals(player);
    }
    
    /**
     * Checks for 5 consecutive marks in rows.
     *
     * @param player the player to check
     * @return true if player has 5 in a row, false otherwise
     */
    private boolean checkRows(int player) {
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col <= boardSize - 5; col++) {
                if (checkConsecutiveMarks(row, col, 0, 1, player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Checks for 5 consecutive marks in columns.
     *
     * @param player the player to check
     * @return true if player has 5 in a column, false otherwise
     */
    private boolean checkColumns(int player) {
        for (int col = 0; col < boardSize; col++) {
            for (int row = 0; row <= boardSize - 5; row++) {
                if (checkConsecutiveMarks(row, col, 1, 0, player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Checks for 5 consecutive marks in diagonals.
     *
     * @param player the player to check
     * @return true if player has 5 in a diagonal, false otherwise
     */
    private boolean checkDiagonals(int player) {
        for (int row = 0; row <= boardSize - 5; row++) {
            for (int col = 0; col <= boardSize - 5; col++) {
                if (checkConsecutiveMarks(row, col, 1, 1, player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Checks for 5 consecutive marks in anti-diagonals.
     *
     * @param player the player to check
     * @return true if player has 5 in an anti-diagonal, false otherwise
     */
    private boolean checkAntiDiagonals(int player) {
        for (int row = 0; row <= boardSize - 5; row++) {
            for (int col = 4; col < boardSize; col++) {
                if (checkConsecutiveMarks(row, col, 1, -1, player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check if there are 5 consecutive marks in a given direction.
     *
     * @param startRow starting row index
     * @param startCol starting column index
     * @param deltaRow row increment for each step
     * @param deltaCol column increment for each step
     * @param player the player to check
     * @return true if 5 consecutive marks found, false otherwise
     */
    private boolean checkConsecutiveMarks(int startRow, int startCol, int deltaRow, int deltaCol, int player) {
        for (int i = 0; i < 5; i++) {
            int currentRow = startRow + i * deltaRow;
            int currentCol = startCol + i * deltaCol;
            
            // Check bounds
            if (currentRow < 0 || currentRow >= boardSize || 
                currentCol < 0 || currentCol >= boardSize) {
                return false;
            }
            
            // Check if mark matches player
            if (board[currentRow][currentCol] != player) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Places a mark on the board for the specified player at the given position.
     * This method assumes the move has already been validated.
     *
     * @param row the row index where to place the mark
     * @param col the column index where to place the mark
     * @param player the player placing the mark (1 for player1, 2 for player2)
     */
    public void placeMark(int row, int col, int player) {
        board[row][col] = player;
    }
    
    /**
     * Clears the board to reset the game state.
     */
    public void clearBoard() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = 0;
            }
        }
    }
    
    /**
     * Gets the current board state.
     *
     * @return a copy of the current board state
     */
    public int[][] getBoard() {
        int[][] boardCopy = new int[boardSize][boardSize];
        for (int i = 0; i < boardSize; i++) {
            System.arraycopy(board[i], 0, boardCopy[i], 0, boardSize);
        }
        return boardCopy;
    }
}