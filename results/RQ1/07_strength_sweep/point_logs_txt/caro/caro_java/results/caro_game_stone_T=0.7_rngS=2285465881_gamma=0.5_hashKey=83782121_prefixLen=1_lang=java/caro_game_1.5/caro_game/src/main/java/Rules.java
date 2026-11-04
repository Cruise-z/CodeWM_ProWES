/**
 * Rules class defines the core game rules for the Caro game.
 * It handles validation of moves and checking win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Constructor initializes the game board with empty cells.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     * 
     * @param row The row index where the move is attempted
     * @param col The column index where the move is attempted
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, char playerSymbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // Check if the player symbol is valid
        if (playerSymbol != 'X' && playerSymbol != 'O') {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if a player has won the game.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check horizontal, vertical, and diagonal directions
        return checkDirection(row, col, playerSymbol, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerSymbol, 1, 0) ||   // Vertical
               checkDirection(row, col, playerSymbol, 1, 1) ||   // Diagonal /
               checkDirection(row, col, playerSymbol, 1, -1);    // Diagonal \
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param playerSymbol The symbol representing the player
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, char playerSymbol, int deltaRow, int deltaCol) {
        int count = 1; // Count includes the current position
        
        // Check in positive direction
        count += countInDirection(row, col, playerSymbol, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, playerSymbol, -deltaRow, -deltaCol);
        
        return count >= 5; // Win condition: 5 in a row
    }
    
    /**
     * Counts consecutive pieces in a given direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param playerSymbol The symbol representing the player
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return Number of consecutive pieces in the specified direction
     */
    private int countInDirection(int row, int col, char playerSymbol, int deltaRow, int deltaCol) {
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
     * Places a player's symbol on the board at the specified position.
     * 
     * @param row The row index where the piece is placed
     * @param col The column index where the piece is placed
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     */
    public void placePiece(int row, int col, char playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
        }
    }
    
    /**
     * Gets the current state of the board.
     * 
     * @return A 2D array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}