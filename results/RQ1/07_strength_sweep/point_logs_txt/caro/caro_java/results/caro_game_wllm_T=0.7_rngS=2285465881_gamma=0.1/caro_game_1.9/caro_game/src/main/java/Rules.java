/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board represented as a 2D array */
    private static final int BOARD_SIZE = 15;
    private final char[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty cells
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within the board boundaries
     * and the cell is currently empty.
     * 
     * @param row the row index of the position
     * @param col the column index of the position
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
     * Checks if a player has won the game after making a move.
     * A player wins by getting five of their pieces in a row horizontally,
     * vertically, or diagonally.
     * 
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @param player the character representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char player) {
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal \
               checkDirection(row, col, player, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     * 
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @param player the character representing the player ('X' or 'O')
     * @param deltaRow the row increment for the direction being checked
     * @param deltaCol the column increment for the direction being checked
     * @return true if a winning line is found, false otherwise
     */
    private boolean checkDirection(int row, int col, char player, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move itself
        
        // Check in the positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param row the row index of the starting position
     * @param col the column index of the starting position
     * @param player the character representing the player ('X' or 'O')
     * @param deltaRow the row increment for the direction being checked
     * @param deltaCol the column increment for the direction being checked
     * @return the number of consecutive pieces in that direction
     */
    private int countInDirection(int row, int col, char player, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == player) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Places a player's piece on the board at the specified position.
     * This method assumes the move has already been validated.
     * 
     * @param row the row index where the piece should be placed
     * @param col the column index where the piece should be placed
     * @param player the character representing the player ('X' or 'O')
     */
    public void placePiece(int row, int col, char player) {
        board[row][col] = player;
    }
}