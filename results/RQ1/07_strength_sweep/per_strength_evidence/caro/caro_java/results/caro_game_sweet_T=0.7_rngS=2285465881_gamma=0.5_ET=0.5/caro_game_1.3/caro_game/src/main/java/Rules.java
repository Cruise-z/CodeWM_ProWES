/**
 * Rules class defines the core game rules and win conditions for the Caro game.
 * This class encapsulates all the logical checks needed to validate moves and determine win states.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The board state represented as a 2D array. */
    private char[][] board;
    
    /** The current board size. */
    private int boardSize;
    
    /**
     * Constructor initializes the game rules with a default board size.
     */
    public Rules() {
        this.boardSize = DEFAULT_BOARD_SIZE;
        this.board = new char[boardSize][boardSize];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move at the specified position is valid according to the game rules.
     * A move is valid if the position is within the board boundaries and the cell is empty.
     *
     * @param row The row index of the position to check.
     * @param col The column index of the position to check.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Updates the board with a player's move at the specified position.
     * This method assumes the move is already validated.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     */
    public void makeMove(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their symbols in a row horizontally, vertically, or diagonally.
     *
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check horizontal lines
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j <= boardSize - 5; j++) {
                if (checkConsecutive(i, j, 0, 1, playerSymbol)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (checkConsecutive(i, j, 1, 0, playerSymbol)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 0; j <= boardSize - 5; j++) {
                if (checkConsecutive(i, j, 1, 1, playerSymbol)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 4; j < boardSize; j++) {
                if (checkConsecutive(i, j, 1, -1, playerSymbol)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check for consecutive symbols in a specific direction.
     *
     * @param startRow The starting row index.
     * @param startCol The starting column index.
     * @param deltaRow The row increment for each step.
     * @param deltaCol The column increment for each step.
     * @param playerSymbol The symbol to check for.
     * @return true if there are 5 consecutive symbols, false otherwise.
     */
    private boolean checkConsecutive(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check if the current position is within bounds
            if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
                return false;
            }
            
            // Check if the symbol matches
            if (board[row][col] != playerSymbol) {
                return false;
            }
        }
        return true;
    }
}