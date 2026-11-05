/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** The size of the game board (n x n). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array of characters. */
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
     * Checks if a move at the specified position is valid.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if a player has won the game by getting five consecutive symbols
     * in a horizontal, vertical, or diagonal line.
     *
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @param symbol the symbol of the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char symbol) {
        // Check horizontal line
        if (checkDirection(row, col, 0, 1, symbol) >= 5) {
            return true;
        }
        
        // Check vertical line
        if (checkDirection(row, col, 1, 0, symbol) >= 5) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(row, col, 1, 1, symbol) >= 5) {
            return true;
        }
        
        // Check diagonal (bottom-left to top-right)
        return checkDirection(row, col, 1, -1, symbol) >= 5;
    }
    
    /**
     * Helper method to count consecutive symbols in a specific direction.
     *
     * @param row starting row index
     * @param col starting column index
     * @param deltaRow row increment per step
     * @param deltaCol column increment per step
     * @param symbol the symbol to count
     * @return number of consecutive symbols including the starting position
     */
    private int checkDirection(int row, int col, int deltaRow, int deltaCol, char symbol) {
        int count = 1; // Count the current position
        
        // Count in positive direction
        int r = row + deltaRow;
        int c = col + deltaCol;
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE 
               && board[r][c] == symbol) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }
        
        // Count in negative direction
        r = row - deltaRow;
        c = col - deltaCol;
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE 
               && board[r][c] == symbol) {
            count++;
            r -= deltaRow;
            c -= deltaCol;
        }
        
        return count;
    }
    
    /**
     * Places a symbol on the board at the specified position.
     *
     * @param row the row index where the symbol should be placed
     * @param col the column index where the symbol should be placed
     * @param symbol the symbol to place on the board
     * @return true if the symbol was placed successfully, false otherwise
     */
    public boolean placeSymbol(int row, int col, char symbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = symbol;
        return true;
    }
    
    /**
     * Gets the current state of the board.
     *
     * @return a 2D array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}