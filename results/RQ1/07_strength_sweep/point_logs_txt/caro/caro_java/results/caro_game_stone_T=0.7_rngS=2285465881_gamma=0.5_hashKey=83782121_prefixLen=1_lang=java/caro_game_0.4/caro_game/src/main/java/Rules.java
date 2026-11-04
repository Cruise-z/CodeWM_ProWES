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
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within bounds and the cell is empty.
     * 
     * @param row The row index of the position to validate.
     * @param col The column index of the position to validate.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if a player has won the game after making a move.
     * A player wins by getting five of their symbols in a row horizontally,
     * vertically, or diagonally.
     * 
     * @param row The row index of the last move made.
     * @param col The column index of the last move made.
     * @param symbol The symbol of the player who made the last move.
     * @return true if the player with the given symbol has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char symbol) {
        // Check horizontal line
        if (checkDirection(row, col, symbol, 0, 1)) {
            return true;
        }
        
        // Check vertical line
        if (checkDirection(row, col, symbol, 1, 0)) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(row, col, symbol, 1, 1)) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        return checkDirection(row, col, symbol, 1, -1);
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row index.
     * @param col Starting column index.
     * @param symbol The symbol to check for.
     * @param deltaRow Row increment for the direction.
     * @param deltaCol Column increment for the direction.
     * @return true if a sequence of five consecutive symbols is found in the given direction, false otherwise.
     */
    private boolean checkDirection(int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the current position
        
        // Check in positive direction
        count += countInDirection(row, col, symbol, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, symbol, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Counts consecutive symbols in a given direction from a starting position.
     * 
     * @param row Starting row index.
     * @param col Starting column index.
     * @param symbol The symbol to count.
     * @param deltaRow Row increment for the direction.
     * @param deltaCol Column increment for the direction.
     * @return Number of consecutive symbols found in the given direction.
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
     * This method assumes the move has already been validated.
     * 
     * @param row The row index where the symbol should be placed.
     * @param col The column index where the symbol should be placed.
     * @param symbol The symbol to place on the board.
     */
    public void placeSymbol(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
    
    /**
     * Gets the current state of the game board.
     * 
     * @return A 2D array representing the current game board state.
     */
    public char[][] getBoard() {
        return board;
    }
}