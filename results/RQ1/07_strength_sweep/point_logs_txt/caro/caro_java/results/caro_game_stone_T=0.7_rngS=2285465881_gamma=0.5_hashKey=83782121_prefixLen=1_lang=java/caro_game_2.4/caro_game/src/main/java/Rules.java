/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** Current player's symbol. */
    private char currentPlayerSymbol;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayerSymbol = 'X';
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     *
     * @param row The row index where the move is to be placed.
     * @param col The column index where the move is to be placed.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a move on the board.
     *
     * @param row The row index where the move is to be placed.
     * @param col The column index where the move is to be placed.
     * @param symbol The symbol to place on the board.
     * @return true if the move was successfully placed, false otherwise.
     */
    public boolean placeMove(int row, int col, char symbol) {
        if (isValidMove(row, col)) {
            board[row][col] = symbol;
            return true;
        }
        return false;
    }
    
    /**
     * Checks if the current player has won the game.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the current player.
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
     * Helper method to check consecutive symbols in a specific direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param symbol The symbol to count.
     * @param deltaRow Row increment for direction.
     * @param deltaCol Column increment for direction.
     * @return true if five consecutive symbols are found, false otherwise.
     */
    private boolean checkDirection(int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the initial position
        
        // Check in positive direction
        count += countInDirection(row, col, symbol, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, symbol, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive symbols in one direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param symbol The symbol to count.
     * @param deltaRow Row increment for direction.
     * @param deltaCol Column increment for direction.
     * @return Number of consecutive symbols found.
     */
    private int countInDirection(int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < DEFAULT_BOARD_SIZE &&
               currentCol >= 0 && currentCol < DEFAULT_BOARD_SIZE &&
               board[currentRow][currentCol] == symbol) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Switches the current player's symbol.
     */
    public void switchPlayer() {
        currentPlayerSymbol = (currentPlayerSymbol == 'X') ? 'O' : 'X';
    }
    
    /**
     * Gets the current player's symbol.
     *
     * @return The current player's symbol.
     */
    public char getCurrentPlayerSymbol() {
        return currentPlayerSymbol;
    }
}