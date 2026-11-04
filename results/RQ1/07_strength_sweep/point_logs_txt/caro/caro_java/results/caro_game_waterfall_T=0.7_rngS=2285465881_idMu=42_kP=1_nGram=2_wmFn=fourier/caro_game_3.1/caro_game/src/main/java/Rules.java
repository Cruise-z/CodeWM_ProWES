/**
 * Rules class encapsulates the core game rules for Caro.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array of characters. */
    private char[][] board;
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** 
     * Constructor initializes the game board with empty cells.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with empty cells
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within the board boundaries
     * and the cell is empty.
     *
     * @param row the row position to validate
     * @param col the column position to validate
     * @return true if the move is valid, false otherwise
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
     * Checks if the specified player has won the game.
     * A player wins by getting five or more of their symbols in a row
     * horizontally, vertically, or diagonally.
     *
     * @param playerSymbol the symbol of the player to check for a win
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(row, col, 0, 1, playerSymbol)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (checkLine(row, col, 1, 0, playerSymbol)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(row, col, 1, 1, playerSymbol)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (checkLine(row, col, 1, -1, playerSymbol)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Updates the game board with a player's move.
     *
     * @param row the row position where the move is made
     * @param col the column position where the move is made
     * @param playerSymbol the symbol of the player making the move
     */
    public void makeMove(int row, int col, char playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
        }
    }
    
    /**
     * Helper method to check if there are five consecutive symbols in a line.
     *
     * @param startRow the starting row position
     * @param startCol the starting column position
     * @param deltaRow the row increment for each step
     * @param deltaCol the column increment for each step
     * @param playerSymbol the symbol to check for
     * @return true if there are five consecutive symbols, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            if (board[row][col] != playerSymbol) {
                return false;
            }
        }
        return true;
    }
}