/**
 * Rules class defines the core game rules and win conditions for the Caro game.
 * This class encapsulates all the logical checks required to validate moves and determine winners.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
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
     * Constructor that allows specifying a custom board size.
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
     * Checks if a move at the specified position is valid.
     * A move is valid if the position is within the board boundaries and the cell is empty.
     *
     * @param row The row index of the position.
     * @param col The column index of the position.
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
     * Places a stone on the board at the specified position.
     * This method assumes the move has already been validated.
     *
     * @param row The row index where the stone will be placed.
     * @param col The column index where the stone will be placed.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     */
    public void placeStone(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five stones in a row horizontally, vertically, or diagonally.
     *
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check horizontal lines
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j <= boardSize - 5; j++) {
                if (checkLine(i, j, 0, 1, playerSymbol)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (checkLine(i, j, 1, 0, playerSymbol)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 0; j <= boardSize - 5; j++) {
                if (checkLine(i, j, 1, 1, playerSymbol)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 4; j < boardSize; j++) {
                if (checkLine(i, j, 1, -1, playerSymbol)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there are five consecutive stones of the same type in a line.
     *
     * @param startRow The starting row index of the line.
     * @param startCol The starting column index of the line.
     * @param deltaRow The row increment for each step in the line.
     * @param deltaCol The column increment for each step in the line.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if there are five consecutive stones, false otherwise.
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check if the current position is out of bounds
            if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
                return false;
            }
            
            // Check if the current cell matches the player symbol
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