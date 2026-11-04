/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Initializes a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move at the specified position is valid.
     *
     * @param row The row index of the position to check
     * @param col The column index of the position to check
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a piece on the board at the specified position.
     *
     * @param row The row index where the piece will be placed
     * @param col The column index where the piece will be placed
     * @param piece The piece to place ('X' or 'O')
     * @throws IllegalArgumentException if the move is invalid
     */
    public void makeMove(int row, int col, char piece) {
        if (!isValidMove(row, col)) {
            throw new IllegalArgumentException("Invalid move at position (" + row + ", " + col + ")");
        }
        
        board[row][col] = piece;
    }
    
    /**
     * Checks if the specified player has won the game.
     *
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param piece The piece of the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char piece) {
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, piece, 0, 1) ||   // Horizontal
               checkDirection(row, col, piece, 1, 0) ||   // Vertical
               checkDirection(row, col, piece, 1, 1) ||   // Diagonal \
               checkDirection(row, col, piece, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row The starting row index
     * @param col The starting column index
     * @param piece The piece to check for
     * @param deltaRow The row step for checking
     * @param deltaCol The column step for checking
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, char piece, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move
        
        // Check in positive direction
        count += countInDirection(row, col, piece, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, piece, -deltaRow, -deltaCol);
        
        return count >= 5; // Win condition: 5 in a row
    }
    
    /**
     * Helper method to count pieces in one direction from a starting point.
     *
     * @param row The starting row index
     * @param col The starting column index
     * @param piece The piece to count
     * @param deltaRow The row step for counting
     * @param deltaCol The column step for counting
     * @return The number of consecutive pieces of the specified type
     */
    private int countInDirection(int row, int col, char piece, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == piece) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
}