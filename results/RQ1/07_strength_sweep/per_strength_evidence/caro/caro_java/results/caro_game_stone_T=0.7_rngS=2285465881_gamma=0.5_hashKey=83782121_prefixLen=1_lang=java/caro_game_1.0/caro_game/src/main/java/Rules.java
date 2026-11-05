/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game */
    private static final int DEFAULT_BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array */
    private final char[][] board;
    
    /** Current player symbol */
    private char currentPlayer;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 'X';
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
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param row The row index where the move is to be placed
     * @param col The column index where the move is to be placed
     * @param playerSymbol The symbol of the player making the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, char playerSymbol) {
        // Check if position is within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // Check if it's the correct player's turn (simplified check)
        if (playerSymbol != currentPlayer) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol of the player to check for win
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check horizontal, vertical, and diagonal directions
        return checkDirection(row, col, 0, 1, playerSymbol) ||   // Horizontal
               checkDirection(row, col, 1, 0, playerSymbol) ||   // Vertical
               checkDirection(row, col, 1, 1, playerSymbol) ||   // Diagonal /
               checkDirection(row, col, 1, -1, playerSymbol);    // Diagonal \
    }
    
    /**
     * Helper method to check for winning pattern in a specific direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param playerSymbol The symbol of the player to check
     * @return true if a winning pattern is found in this direction, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 1; // Count the current piece
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, playerSymbol);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, playerSymbol);
        
        // Win condition: 5 consecutive pieces
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param row Starting row index
     * @param col Starting column index
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param playerSymbol The symbol of the player to count
     * @return Number of consecutive pieces found in this direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < DEFAULT_BOARD_SIZE && c >= 0 && c < DEFAULT_BOARD_SIZE) {
            if (board[r][c] == playerSymbol) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
    
    /**
     * Records a move on the board.
     * 
     * @param row The row index where the move is placed
     * @param col The column index where the move is placed
     * @param playerSymbol The symbol of the player making the move
     */
    public void recordMove(int row, int col, char playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
            // Switch player for next turn
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }
    }
    
    /**
     * Gets the current player symbol.
     * 
     * @return The symbol of the current player
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
}