/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array of characters. */
    private char[][] board;
    
    /** The current board size. */
    private int boardSize;
    
    /**
     * Constructs a new Rules instance with a default board size.
     */
    public Rules() {
        this(DEFAULT_BOARD_SIZE);
    }
    
    /**
     * Constructs a new Rules instance with a specified board size.
     *
     * @param boardSize The size of the game board.
     */
    public Rules(int boardSize) {
        this.boardSize = boardSize;
        this.board = new char[boardSize][boardSize];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     * Empty cells are represented by a space character.
     */
    private void initializeBoard() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     * A move is valid if:
     * 1. The position is within the board boundaries.
     * 2. The cell at the specified position is empty.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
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
     * Makes a move on the board for the specified player.
     * This method updates the board state with the player's symbol.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @param playerSymbol The symbol of the player making the move.
     * @return true if the move was successfully made, false otherwise.
     */
    public boolean makeMove(int row, int col, char playerSymbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = playerSymbol;
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @param playerSymbol The symbol of the player to check for a win.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check horizontal lines
        for (int i = 0; i < boardSize; i++) {
            if (checkLine(i, 0, 0, 1, playerSymbol)) {
                return true;
            }
        }
        
        // Check vertical lines
        for (int j = 0; j < boardSize; j++) {
            if (checkLine(0, j, 1, 0, playerSymbol)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= boardSize - 5; i++) {
            if (checkLine(i, 0, 1, 1, playerSymbol)) {
                return true;
            }
        }
        for (int j = 0; j <= boardSize - 5; j++) {
            if (checkLine(0, j, 1, 1, playerSymbol)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= boardSize - 5; i++) {
            if (checkLine(i, boardSize - 1, 1, -1, playerSymbol)) {
                return true;
            }
        }
        for (int j = 4; j < boardSize; j++) {
            if (checkLine(0, j, 1, -1, playerSymbol)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if a line of five consecutive cells contains
     * the specified player symbol.
     *
     * @param startRow The starting row index of the line.
     * @param startCol The starting column index of the line.
     * @param deltaRow The row increment for moving along the line.
     * @param deltaCol The column increment for moving along the line.
     * @param playerSymbol The symbol to check for in the line.
     * @return true if a line of five consecutive cells contains the player symbol,
     *         false otherwise.
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check bounds
            if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
                return false;
            }
            
            // Check if the cell matches the player symbol
            if (board[row][col] != playerSymbol) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Gets the current board state.
     *
     * @return A 2D array representing the current board state.
     */
    public char[][] getBoard() {
        return board;
    }
    
    /**
     * Gets the board size.
     *
     * @return The size of the game board.
     */
    public int getBoardSize() {
        return boardSize;
    }
}