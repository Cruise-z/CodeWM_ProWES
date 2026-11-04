/**
 * Rules class implements the core game rules for the Caro game.
 * This class validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** 2D array representing the game board. */
    private final int[][] board;
    
    /**
     * Default constructor initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within the board boundaries
     * and the cell is empty (contains 0).
     *
     * @param row The row index of the position to validate
     * @param col The column index of the position to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if cell is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a move is valid without parameters.
     * This is a simplified version for the current implementation.
     * In a real implementation, this would likely take move parameters.
     *
     * @return true for demonstration purposes
     */
    public boolean isValidMove() {
        // This method is kept for compatibility with existing code
        // In a real implementation, it should validate a specific move
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their marks in a row horizontally,
     * vertically, or diagonally.
     *
     * @param player The player ID (1 or 2) to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player) {
        // Check all possible winning patterns on the board
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] == player) {
                    // Check horizontal
                    if (checkDirection(player, row, col, 0, 1)) {
                        return true;
                    }
                    // Check vertical
                    if (checkDirection(player, row, col, 1, 0)) {
                        return true;
                    }
                    // Check diagonal (top-left to bottom-right)
                    if (checkDirection(player, row, col, 1, 1)) {
                        return true;
                    }
                    // Check diagonal (top-right to bottom-left)
                    if (checkDirection(player, row, col, 1, -1)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Checks if a player has won in a specific direction.
     * This helper method checks consecutive marks in a given direction.
     *
     * @param player The player ID (1 or 2) to check
     * @param row The starting row position
     * @param col The starting column position
     * @param deltaRow The row increment for checking direction
     * @param deltaCol The column increment for checking direction
     * @return true if the player has five consecutive marks in that direction, false otherwise
     */
    private boolean checkDirection(int player, int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row;
        int currentCol = col;
        
        // Count consecutive marks in positive direction
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == player) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        // Reset to starting position and count in negative direction
        currentRow = row - deltaRow;
        currentCol = col - deltaCol;
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == player) {
            count++;
            currentRow -= deltaRow;
            currentCol -= deltaCol;
        }
        
        // If we found 5 or more consecutive marks, the player has won
        return count >= 5;
    }
    
    /**
     * Checks win condition for the current game state.
     * This is a simplified version for the current implementation.
     * In a real implementation, this would likely take a player parameter.
     *
     * @return false for demonstration purposes
     */
    public boolean checkWinCondition() {
        // This method is kept for compatibility with existing code
        // In a real implementation, it should check the current game state
        return false;
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     * This method assumes the move is already validated.
     *
     * @param player The player ID (1 or 2) placing the mark
     * @param row The row index where the mark is placed
     * @param col The column index where the mark is placed
     */
    public void placeMark(int player, int row, int col) {
        board[row][col] = player;
    }
    
    /**
     * Gets the current state of the game board.
     *
     * @return A copy of the current board state
     */
    public int[][] getBoardState() {
        int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++) {
            System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
        }
        return boardCopy;
    }
}