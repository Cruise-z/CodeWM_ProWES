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
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five or more consecutive marks in a row,
     * column, or diagonal.
     *
     * @param player the player to check for win condition (1 or 2)
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player) {
        // Check all possible winning patterns on the board
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                if (board[row][col] == player) {
                    // Check horizontal, vertical, and both diagonals
                    if (checkDirection(player, row, col, 0, 1) ||   // Horizontal
                        checkDirection(player, row, col, 1, 0) ||   // Vertical
                        checkDirection(player, row, col, 1, 1) ||   // Diagonal \
                        checkDirection(player, row, col, 1, -1)) {  // Diagonal /
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param player the player to check
     * @param row starting row position
     * @param col starting column position
     * @param deltaRow row increment for direction checking
     * @param deltaCol column increment for direction checking
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row;
        int currentCol = col;
        
        // Count consecutive marks in the positive direction
        while (currentRow >= 0 && currentRow < boardSize && 
               currentCol >= 0 && currentCol < boardSize &&
               board[currentRow][currentCol] == player) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        // Reset to starting position and count in negative direction
        currentRow = row - deltaRow;
        currentCol = col - deltaCol;
        while (currentRow >= 0 && currentRow < boardSize && 
               currentCol >= 0 && currentCol < boardSize &&
               board[currentRow][currentCol] == player) {
            count++;
            currentRow -= deltaRow;
            currentCol -= deltaCol;
        }
        
        // Subtract 1 because we counted the starting position twice
        return count >= 5;
    }
    
    /**
     * Places a mark on the board for the specified player at the given position.
     * This method assumes the move has been validated.
     *
     * @param player the player making the move (1 or 2)
     * @param row the row index where the mark is placed
     * @param col the column index where the mark is placed
     */
    public void placeMark(int player, int row, int col) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
        }
    }
    
    /**
     * Checks if the game board is full (no empty positions left).
     *
     * @return true if the board is full, false otherwise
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
}