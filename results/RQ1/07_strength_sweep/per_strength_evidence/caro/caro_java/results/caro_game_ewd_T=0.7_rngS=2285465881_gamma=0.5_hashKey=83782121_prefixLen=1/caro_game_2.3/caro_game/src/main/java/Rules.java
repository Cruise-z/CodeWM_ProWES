/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final char[][] board;
    
    /**
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty cells
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     *
     * @param row The row index where the move is to be placed.
     * @param col The column index where the move is to be placed.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if a player has won the game.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, 0, 1, playerSymbol) ||   // Horizontal
               checkDirection(row, col, 1, 0, playerSymbol) ||   // Vertical
               checkDirection(row, col, 1, 1, playerSymbol) ||   // Diagonal /
               checkDirection(row, col, 1, -1, playerSymbol);    // Diagonal \
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment for the direction.
     * @param deltaCol Column increment for the direction.
     * @param playerSymbol The symbol representing the player.
     * @return true if a winning sequence is found, false otherwise.
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 1; // Count the current piece
        
        // Check in the positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, playerSymbol);
        
        // Check in the negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, playerSymbol);
        
        // If 5 or more pieces are connected, the player wins
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in a specific direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment for the direction.
     * @param deltaCol Column increment for the direction.
     * @param playerSymbol The symbol representing the player.
     * @return The number of consecutive pieces in the specified direction.
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == playerSymbol) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Places a move on the board.
     *
     * @param row The row index where the move is to be placed.
     * @param col The column index where the move is to be placed.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the move was successfully placed, false otherwise.
     */
    public boolean placeMove(int row, int col, char playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }
}