/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 19;
    private final char[][] board;
    
    /** 
     * Default constructor for Rules.
     * Initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with empty cells
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within the board boundaries
     * and the cell is currently empty.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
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
     * Checks if the specified player has won the game.
     * A player wins by getting five or more of their marks in a row
     * horizontally, vertically, or diagonally.
     *
     * @param player the player to check for a win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char player) {
        // Check all possible winning patterns
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == player) {
                    // Check horizontal
                    if (checkDirection(i, j, 0, 1, player)) {
                        return true;
                    }
                    // Check vertical
                    if (checkDirection(i, j, 1, 0, player)) {
                        return true;
                    }
                    // Check diagonal (top-left to bottom-right)
                    if (checkDirection(i, j, 1, 1, player)) {
                        return true;
                    }
                    // Check diagonal (top-right to bottom-left)
                    if (checkDirection(i, j, 1, -1, player)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check if there are five consecutive marks in a given direction.
     *
     * @param row the starting row
     * @param col the starting column
     * @param deltaRow the row increment for the direction
     * @param deltaCol the column increment for the direction
     * @param player the player whose marks we're looking for
     * @return true if there are five consecutive marks in that direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, char player) {
        int count = 0;
        int currentRow = row;
        int currentCol = col;
        
        // Count in the positive direction
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == player) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        // Reset to starting position and count in the negative direction
        currentRow = row - deltaRow;
        currentCol = col - deltaCol;
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE && 
               board[currentRow][currentCol] == player) {
            count++;
            currentRow -= deltaRow;
            currentCol -= deltaCol;
        }
        
        // Subtract one because we counted the starting position twice
        return count >= 5;
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     * Assumes the move is valid.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @param player the player whose mark will be placed
     */
    public void placeMark(int row, int col, char player) {
        board[row][col] = player;
    }
}