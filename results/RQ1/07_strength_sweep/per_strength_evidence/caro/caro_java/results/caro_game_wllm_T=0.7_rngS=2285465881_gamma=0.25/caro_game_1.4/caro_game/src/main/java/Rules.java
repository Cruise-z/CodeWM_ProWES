/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board representation - 2D array to store game state. */
    private final char[][] board;
    
    /** Current player symbol. */
    private char currentPlayer;
    
    /**
     * Constructs a new Rules instance with a default-sized board.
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
     * Checks if a move at the specified position is valid.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row The row index of the position.
     * @param col The column index of the position.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Places a move on the board for the current player.
     *
     * @param row The row index where the move should be placed.
     * @param col The column index where the move should be placed.
     * @return true if the move was successfully placed, false otherwise.
     */
    public boolean placeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        // Switch player for next turn
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     * Win condition is achieved by placing 5 consecutive symbols in a row,
     * column, or diagonal.
     *
     * @return true if the current player has won, false otherwise.
     */
    public boolean checkWinCondition() {
        // Check rows
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            if (checkConsecutiveInLine(i, 0, 0, 1)) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
            if (checkConsecutiveInLine(0, j, 1, 0)) {
                return true;
            }
        }
        
        // Check diagonals
        // Main diagonals
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            if (checkConsecutiveInLine(i, 0, 1, 1)) {
                return true;
            }
            if (checkConsecutiveInLine(i, DEFAULT_BOARD_SIZE - 1, 1, -1)) {
                return true;
            }
        }
        
        // Secondary diagonals
        for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
            if (checkConsecutiveInLine(0, j, 1, 1)) {
                return true;
            }
            if (checkConsecutiveInLine(0, DEFAULT_BOARD_SIZE - 1 - j, 1, -1)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check for 5 consecutive identical symbols in a given direction.
     *
     * @param startRow Starting row index.
     * @param startCol Starting column index.
     * @param deltaRow Row increment per step.
     * @param deltaCol Column increment per step.
     * @return true if 5 consecutive symbols are found, false otherwise.
     */
    private boolean checkConsecutiveInLine(int startRow, int startCol, int deltaRow, int deltaCol) {
        char playerSymbol = currentPlayer;
        int count = 0;
        
        int row = startRow;
        int col = startCol;
        
        while (row >= 0 && row < DEFAULT_BOARD_SIZE && 
               col >= 0 && col < DEFAULT_BOARD_SIZE) {
            
            if (board[row][col] == playerSymbol) {
                count++;
                if (count == 5) {
                    return true;
                }
            } else {
                count = 0;
            }
            
            row += deltaRow;
            col += deltaCol;
        }
        
        return false;
    }
    
    /**
     * Gets the current player symbol.
     *
     * @return The current player symbol ('X' or 'O').
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Gets the character at a specific position on the board.
     *
     * @param row The row index.
     * @param col The column index.
     * @return The character at the specified position (' ', 'X', or 'O').
     */
    public char getCell(int row, int col) {
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return ' ';
        }
        return board[row][col];
    }
}