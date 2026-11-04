/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 19;
    
    /** Game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /**
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty spaces.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move is valid according to Caro game rules.
     * 
     * @param row The row index where the move is attempted.
     * @param col The column index where the move is attempted.
     * @param symbol The symbol ('X' or 'O') attempting the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col, char symbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // In a more complex implementation, additional rules could be checked here
        // For now, we only validate position and occupancy
        
        return true;
    }
    
    /**
     * Places a symbol on the board at the specified position.
     * 
     * @param row The row index where the symbol is placed.
     * @param col The column index where the symbol is placed.
     * @param symbol The symbol ('X' or 'O') to place on the board.
     */
    public void placeSymbol(int row, int col, char symbol) {
        if (isValidMove(row, col, symbol)) {
            board[row][col] = symbol;
        }
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The last move row position.
     * @param col The last move column position.
     * @param symbol The symbol of the player who made the last move.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char symbol) {
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, symbol, 0, 1) ||   // Horizontal
               checkDirection(row, col, symbol, 1, 0) ||   // Vertical
               checkDirection(row, col, symbol, 1, 1) ||   // Diagonal \
               checkDirection(row, col, symbol, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for winning condition in a specific direction.
     * 
     * @param row Starting row position.
     * @param col Starting column position.
     * @param symbol The symbol to check for.
     * @param deltaRow Row increment for direction checking.
     * @param deltaCol Column increment for direction checking.
     * @return true if five consecutive symbols are found in the direction, false otherwise.
     */
    private boolean checkDirection(int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move itself
        
        // Check in positive direction
        count += countInDirection(row, col, symbol, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, symbol, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive symbols in one direction.
     * 
     * @param row Starting row position.
     * @param col Starting column position.
     * @param symbol The symbol to count.
     * @param deltaRow Row increment for direction checking.
     * @param deltaCol Column increment for direction checking.
     * @return Number of consecutive symbols found in the specified direction.
     */
    private int countInDirection(int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol] == symbol) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
}