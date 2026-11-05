/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The board size for the Caro game. Default is 15x15. */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final String[][] board;
    
    /**
     * Constructor initializes the game board.
     */
    public Rules() {
        this.board = new String[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty cells
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = "";
            }
        }
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     *
     * @param row The row index where the move is attempted.
     * @param col The column index where the move is attempted.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (!board[row][col].isEmpty()) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if a player has won the game.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, String playerSymbol) {
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, 0, 1, playerSymbol) ||   // Horizontal
               checkDirection(row, col, 1, 0, playerSymbol) ||   // Vertical
               checkDirection(row, col, 1, 1, playerSymbol) ||   // Diagonal /
               checkDirection(row, col, 1, -1, playerSymbol);    // Diagonal \
    }
    
    /**
     * Helper method to check win condition in a specific direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment for direction.
     * @param deltaCol Column increment for direction.
     * @param playerSymbol The symbol representing the player.
     * @return true if the player has formed a line of five stones in the specified direction.
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, String playerSymbol) {
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, playerSymbol);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, playerSymbol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment for direction.
     * @param deltaCol Column increment for direction.
     * @param playerSymbol The symbol representing the player.
     * @return Number of consecutive stones in the specified direction.
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, String playerSymbol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE &&
               board[currentRow][currentCol].equals(playerSymbol)) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Places a stone on the board at the specified position.
     *
     * @param row The row index where the stone is placed.
     * @param col The column index where the stone is placed.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the stone was successfully placed, false otherwise.
     */
    public boolean placeStone(int row, int col, String playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }
    
    /**
     * Gets the current state of the board.
     *
     * @return A copy of the board state.
     */
    public String[][] getBoardState() {
        String[][] boardCopy = new String[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++) {
            System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
        }
        return boardCopy;
    }
}