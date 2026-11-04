/**
 * Rules class defines the core game rules for the Caro game.
 * It handles validation of moves and checking win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** Current player symbol. */
    private char currentPlayer;
    
    /**
     * Constructor for Rules class.
     * Initializes the game board with default size.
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
     * Validates if a move is allowed at the specified position.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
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
     * Checks if the current player has won the game.
     * 
     * @param row The row index where the last move was made.
     * @param col The column index where the last move was made.
     * @return true if the current player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col) {
        char playerSymbol = currentPlayer;
        
        // Check horizontal line
        if (checkDirection(row, col, 0, 1, playerSymbol) >= 5) {
            return true;
        }
        
        // Check vertical line
        if (checkDirection(row, col, 1, 0, playerSymbol) >= 5) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(row, col, 1, 1, playerSymbol) >= 5) {
            return true;
        }
        
        // Check diagonal (top-right to bottom-left)
        if (checkDirection(row, col, 1, -1, playerSymbol) >= 5) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to count consecutive pieces in a given direction.
     * 
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment per step.
     * @param deltaCol Column increment per step.
     * @param playerSymbol The player's symbol to count.
     * @return Number of consecutive pieces in the specified direction.
     */
    private int checkDirection(int row, int col, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 1; // Count the current piece
        
        // Count in positive direction
        int r = row + deltaRow;
        int c = col + deltaCol;
        while (r >= 0 && r < DEFAULT_BOARD_SIZE && c >= 0 && c < DEFAULT_BOARD_SIZE &&
               board[r][c] == playerSymbol) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }
        
        // Count in negative direction
        r = row - deltaRow;
        c = col - deltaCol;
        while (r >= 0 && r < DEFAULT_BOARD_SIZE && c >= 0 && c < DEFAULT_BOARD_SIZE &&
               board[r][c] == playerSymbol) {
            count++;
            r -= deltaRow;
            c -= deltaCol;
        }
        
        return count;
    }
    
    /**
     * Places a piece on the board for the current player.
     * 
     * @param row The row index to place the piece.
     * @param col The column index to place the piece.
     * @return true if the piece was placed successfully, false otherwise.
     */
    public boolean placePiece(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        return true;
    }
    
    /**
     * Switches the current player.
     */
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
    
    /**
     * Gets the current player symbol.
     * 
     * @return The current player's symbol.
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
}