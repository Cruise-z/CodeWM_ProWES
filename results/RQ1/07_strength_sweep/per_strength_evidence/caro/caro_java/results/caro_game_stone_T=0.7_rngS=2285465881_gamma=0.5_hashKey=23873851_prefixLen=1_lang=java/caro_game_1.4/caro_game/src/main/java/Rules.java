/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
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
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return True if the move is valid, false otherwise.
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
     * Checks if a player has won the game after making a move.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the player who made the move.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char symbol) {
        // Check horizontal, vertical, and diagonal lines
        return checkDirection(row, col, symbol, 0, 1) ||   // Horizontal
               checkDirection(row, col, symbol, 1, 0) ||   // Vertical
               checkDirection(row, col, symbol, 1, 1) ||   // Diagonal \
               checkDirection(row, col, symbol, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     * 
     * @param row Starting row index.
     * @param col Starting column index.
     * @param symbol Player's symbol.
     * @param deltaRow Row increment for direction checking.
     * @param deltaCol Column increment for direction checking.
     * @return True if a line of five consecutive symbols is found, false otherwise.
     */
    private boolean checkDirection(int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the current cell
        
        // Check in positive direction
        count += countInDirection(row, col, symbol, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, symbol, -deltaRow, -deltaCol);
        
        // Return true if there are 5 consecutive symbols
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive symbols in one direction.
     * 
     * @param row Starting row index.
     * @param col Starting column index.
     * @param symbol Player's symbol.
     * @param deltaRow Row increment for direction checking.
     * @param deltaCol Column increment for direction checking.
     * @return Number of consecutive symbols in the specified direction.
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
    
    /**
     * Places a player's symbol on the board at the specified position.
     * 
     * @param row The row index where the symbol should be placed.
     * @param col The column index where the symbol should be placed.
     * @param symbol The symbol to place on the board.
     * @return True if the symbol was placed successfully, false otherwise.
     */
    public boolean placeSymbol(int row, int col, char symbol) {
        if (isValidMove(row, col)) {
            board[row][col] = symbol;
            return true;
        }
        return false;
    }
}