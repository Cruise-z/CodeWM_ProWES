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
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     *
     * @param row The row coordinate of the move.
     * @param col The column coordinate of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     *
     * @param row The row coordinate where the symbol should be placed.
     * @param col The column coordinate where the symbol should be placed.
     * @param symbol The symbol ('X' or 'O') to place on the board.
     * @return true if the move was successfully placed, false otherwise.
     */
    public boolean placeMove(int row, int col, char symbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = symbol;
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     *
     * @param row The row coordinate of the last move.
     * @param col The column coordinate of the last move.
     * @param symbol The symbol of the current player.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char symbol) {
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, symbol, 0, 1) ||   // Horizontal
               checkDirection(row, col, symbol, 1, 0) ||   // Vertical
               checkDirection(row, col, symbol, 1, 1) ||   // Diagonal /
               checkDirection(row, col, symbol, 1, -1);    // Diagonal \
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row Starting row position.
     * @param col Starting column position.
     * @param symbol Player's symbol to check.
     * @param deltaRow Row increment for direction.
     * @param deltaCol Column increment for direction.
     * @return true if a winning sequence is found, false otherwise.
     */
    private boolean checkDirection(int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move
        
        // Check in positive direction
        count += countInDirection(row, col, symbol, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, symbol, -deltaRow, -deltaCol);
        
        return count >= 5; // Win condition: 5 in a row
    }
    
    /**
     * Counts consecutive symbols in a given direction.
     *
     * @param row Starting row position.
     * @param col Starting column position.
     * @param symbol Player's symbol to count.
     * @param deltaRow Row increment for direction.
     * @param deltaCol Column increment for direction.
     * @return Number of consecutive symbols found.
     */
    private int countInDirection(int row, int col, char symbol, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < board.length &&
               currentCol >= 0 && currentCol < board[0].length &&
               board[currentRow][currentCol] == symbol) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Gets the current state of the board.
     *
     * @return A copy of the board.
     */
    public char[][] getBoard() {
        char[][] boardCopy = new char[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            System.arraycopy(board[i], 0, boardCopy[i], 0, board[i].length);
        }
        return boardCopy;
    }
}